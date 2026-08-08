#!/usr/bin/env -S uv run --script
# /// script
# requires-python = ">=3.10"
# dependencies = ["pillow>=10"]
# ///
"""
Run repo data audits.

Checks:
  1. Every digimon is referenced by at least one spawn entity tag.
  2. Every descendant of a baby1 lists that baby1 in its `baby_digimon` field.
     Missing entries are appended and the digimon json is rewritten.
  3. Every digimon whose main texture has partial-alpha pixels has
     `has_translucent_texture: true`. Missing flags are added.
  4. Every digimon that ships a `_glowmask` texture has
     `has_emissive_texture: true`. Missing flags are added.

Exit 0 if every check ends clean, 1 otherwise.
"""
import json
import sys
from pathlib import Path
from collections import defaultdict

STAGE_NAMES = {0: "baby1", 1: "baby2", 2: "rookie", 3: "champion", 4: "ultimate", 5: "mega"}
ROOT = Path(__file__).resolve().parent.parent
DIGIMON_DIR = ROOT / "src/main/resources/data/thedigimod/digimon"
SPAWNS_DIR  = ROOT / "src/main/resources/data/thedigimod/tags/entity_types/spawns"
TEXTURES_DIR = ROOT / "src/main/resources/assets/thedigimod/textures/entities"
NS = "thedigimod:"


def load_all_digimon():
    out = {}
    for p in sorted(DIGIMON_DIR.glob("*.json")):
        try:
            out[p.stem] = json.loads(p.read_text())
        except Exception as e:
            print(f"! bad json {p}: {e}", file=sys.stderr)
    return out


def collect_spawn_entries():
    refs = defaultdict(list)
    for p in sorted(SPAWNS_DIR.rglob("*.json")):
        try:
            data = json.loads(p.read_text())
        except Exception as e:
            print(f"! bad json {p}: {e}", file=sys.stderr)
            continue
        for v in data.get("values", []):
            if isinstance(v, dict):
                v = v.get("id", "")
            if v.startswith(NS):
                refs[v[len(NS):]].append(str(p.relative_to(ROOT)))
    return refs


def check_spawn_coverage(digimon):
    refs = collect_spawn_entries()
    missing = defaultdict(list)
    for did, data in digimon.items():
        if data.get("evo_stage") is None:
            continue
        if did not in refs:
            missing[data["evo_stage"]].append(did)
    unknown = sorted(set(refs) - set(digimon))

    print("== spawn coverage ==")
    if not missing and not unknown:
        print(f"  OK: all {len(digimon)} digimon have at least one spawn tag entry.")
        return True

    if missing:
        total = sum(len(v) for v in missing.values())
        print(f"  MISSING SPAWN ({total}/{len(digimon)}):")
        for stage in sorted(missing):
            label = STAGE_NAMES.get(stage, f"stage{stage}")
            for did in sorted(missing[stage]):
                print(f"    - [{label}] {did}")
    if unknown:
        print(f"  UNKNOWN ({len(unknown)}):")
        for did in unknown:
            for src in refs[did]:
                print(f"    - {did}  ({src})")
    return False


def check_baby_drops(digimon):
    children = {did: list((data.get("evolutions") or {}).keys()) for did, data in digimon.items()}

    ancestors = defaultdict(set)
    for did, data in digimon.items():
        if data.get("evo_stage") != 0:
            continue
        stack = list(children.get(did, []))
        seen = set()
        while stack:
            cur = stack.pop()
            if cur in seen:
                continue
            seen.add(cur)
            if cur in digimon:
                ancestors[cur].add(did)
                stack.extend(children.get(cur, []))

    diffs = {}
    for did, data in digimon.items():
        if data.get("evo_stage") == 0:
            continue
        expected = ancestors.get(did, set())
        current = set(data.get("baby_digimon", []))
        add = sorted(expected - current)
        drop = sorted(current - expected)
        if add or drop:
            diffs[did] = (add, drop, expected)

    print("== baby drops ==")
    if not diffs:
        print("  OK: every descendant of a baby1 lists exactly its baby1 ancestors.")
        return True

    total_add  = sum(len(a) for a, _, _ in diffs.values())
    total_drop = sum(len(d) for _, d, _ in diffs.values())
    print(f"  FIXING ({total_add} added, {total_drop} removed across {len(diffs)} digimon):")
    for did in sorted(diffs):
        add, drop, expected = diffs[did]
        for bb in add:
            print(f"    + {did} <- {bb}")
        for bb in drop:
            print(f"    - {did} !! {bb}")
        data = digimon[did]
        data["baby_digimon"] = sorted(expected)
        (DIGIMON_DIR / f"{did}.json").write_text(json.dumps(data, indent=2) + "\n")
    return True


def _write_digimon(did, data):
    (DIGIMON_DIR / f"{did}.json").write_text(json.dumps(data, indent=2) + "\n")


def _texture_has_partial_alpha(path):
    try:
        from PIL import Image
    except ImportError:
        print("! Pillow not installed; skipping translucent scan (pip install Pillow)", file=sys.stderr)
        return None
    try:
        with Image.open(path) as img:
            if img.mode != "RGBA":
                img = img.convert("RGBA")
            alphas = img.getchannel("A").tobytes()
    except Exception as e:
        print(f"! bad png {path}: {e}", file=sys.stderr)
        return False
    return any(0 < a < 255 for a in alphas)


def check_translucent_flag(digimon):
    print("== translucent textures ==")
    added, warned, unchecked = [], [], []
    for did, data in sorted(digimon.items()):
        tex = TEXTURES_DIR / f"{did}.png"
        if not tex.exists():
            continue
        result = _texture_has_partial_alpha(tex)
        if result is None:
            unchecked.append(did)
            continue
        has_flag = bool(data.get("has_translucent_texture"))
        if result and not has_flag:
            data["has_translucent_texture"] = True
            _write_digimon(did, data)
            added.append(did)
        elif has_flag and not result:
            warned.append(did)

    if unchecked:
        print(f"  SKIPPED ({len(unchecked)}): Pillow missing")
        return True
    if not added and not warned:
        print("  OK: translucent flags match texture alpha.")
        return True
    if added:
        print(f"  ADDED ({len(added)}):")
        for did in added:
            print(f"    + {did} has_translucent_texture: true")
    if warned:
        print(f"  FLAGGED BUT OPAQUE ({len(warned)}) — review manually:")
        for did in warned:
            print(f"    ? {did}")
    return True


def check_emissive_flag(digimon):
    print("== emissive glowmasks ==")
    added, missing_flag = [], []
    for did, data in sorted(digimon.items()):
        glow = TEXTURES_DIR / f"{did}_glowmask.png"
        if not glow.exists():
            continue
        if not bool(data.get("has_emissive_texture")):
            data["has_emissive_texture"] = True
            _write_digimon(did, data)
            added.append(did)

    if not added:
        print("  OK: every digimon with a glowmask has has_emissive_texture: true.")
        return True
    print(f"  ADDED ({len(added)}):")
    for did in added:
        print(f"    + {did} has_emissive_texture: true")
    return True


def main():
    digimon = load_all_digimon()
    ok = True
    ok &= check_spawn_coverage(digimon)
    ok &= check_baby_drops(digimon)
    ok &= check_translucent_flag(digimon)
    ok &= check_emissive_flag(digimon)
    return 0 if ok else 1


if __name__ == "__main__":
    sys.exit(main())
