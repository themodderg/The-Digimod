#!/usr/bin/env python3
"""Convert a Blockbench .bbmodel (Bedrock/GeckoLib box-UV project) into the
GeckoLib runtime geo.json format. Only handles box-UV cube elements (no
mesh elements), which is what this mod's models use.
"""
import json
import sys


def convert(bbmodel_path, identifier):
    with open(bbmodel_path) as f:
        d = json.load(f)

    groups_by_uuid = {g["uuid"]: g for g in d["groups"]}
    elements_by_uuid = {e["uuid"]: e for e in d["elements"]}

    FACES = ("north", "east", "south", "west", "up", "down")

    def build_cube(elem):
        origin = elem["from"]
        size = [round(t - f, 5) for f, t in zip(elem["from"], elem["to"])]
        # Always emit explicit per-face UV rects straight from Blockbench's
        # "faces" data instead of the box_uv/uv_offset shorthand - some
        # elements in this project have box_uv True but no uv_offset key
        # (custom-adjusted per-face rects), so the shorthand anchor can't be
        # reliably reconstructed for every cube. Per-face UV is what
        # Blockbench actually stores and is unambiguous either way.
        uv = {}
        for face in FACES:
            f = elem["faces"].get(face)
            if f is None or f.get("texture") is None:
                continue
            u1, v1, u2, v2 = f["uv"]
            uv[face] = {"uv": [u1, v1], "uv_size": [u2 - u1, v2 - v1]}
        cube = {
            "origin": origin,
            "size": size,
            "uv": uv,
        }
        inflate = elem.get("inflate", 0)
        if inflate:
            cube["inflate"] = inflate
        rotation = elem.get("rotation")
        if rotation and rotation != [0, 0, 0]:
            cube["pivot"] = elem["origin"]
            cube["rotation"] = rotation
        return cube

    bones = []

    def walk(node, parent_name):
        if isinstance(node, str):
            return  # loose element with no group, shouldn't happen here
        group = groups_by_uuid[node["uuid"]]
        bone = {
            "name": group["name"],
            "pivot": group["origin"],
        }
        if parent_name:
            bone["parent"] = parent_name
        if group.get("rotation") and group["rotation"] != [0, 0, 0]:
            bone["rotation"] = group["rotation"]
        # Not setting bone-level "mirror" here: every cube already gets
        # explicit per-face UV rects straight from Blockbench (see
        # build_cube), which already bake in any flip - a bone-level mirror
        # flag on top of that would double-flip.

        cubes = []
        child_groups = []
        for child in node["children"]:
            if isinstance(child, str):
                cubes.append(build_cube(elements_by_uuid[child]))
            else:
                child_groups.append(child)
        if cubes:
            bone["cubes"] = cubes
        bones.append(bone)

        for child in child_groups:
            walk(child, group["name"])

    for top in d["outliner"]:
        walk(top, None)

    # visible_bounds only affects render-culling frustum sizing, not the mesh
    # itself - derive it from the actual model extents instead of guessing.
    xs, ys, zs = [], [], []
    for e in d["elements"]:
        inflate = e.get("inflate", 0)
        for f, t in ((e["from"], e["to"]),):
            xs += [f[0] - inflate, t[0] + inflate]
            ys += [f[1] - inflate, t[1] + inflate]
            zs += [f[2] - inflate, t[2] + inflate]
    min_x, max_x = min(xs), max(xs)
    min_y, max_y = min(ys), max(ys)
    min_z, max_z = min(zs), max(zs)
    width = max(max_x - min_x, max_z - min_z) / 16
    height = (max_y - min_y) / 16
    offset_y = (min_y + max_y) / 2 / 16

    res = d["resolution"]
    geo = {
        "format_version": "1.12.0",
        "minecraft:geometry": [
            {
                "description": {
                    "identifier": identifier,
                    "texture_width": res["width"],
                    "texture_height": res["height"],
                    "visible_bounds_width": round(width, 3),
                    "visible_bounds_height": round(height, 3),
                    "visible_bounds_offset": [0, round(offset_y, 3), 0],
                },
                "bones": bones,
            }
        ],
    }
    return geo


if __name__ == "__main__":
    bbmodel_path, identifier, out_path = sys.argv[1:4]
    geo = convert(bbmodel_path, identifier)
    with open(out_path, "w") as f:
        json.dump(geo, f, indent=2)
    print(f"wrote {out_path}: {len(geo['minecraft:geometry'][0]['bones'])} bones")
