#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
REPO_ROOT="$(cd "$SCRIPT_DIR/.." && pwd)"

JAVA17_BIN="/usr/lib/jvm/java-17-openjdk-amd64/bin"
JAVAC="$JAVA17_BIN/javac"
JAVA="$JAVA17_BIN/java"

if [[ ! -x "$JAVAC" || ! -x "$JAVA" ]]; then
  echo "Java 17 not found at $JAVA17_BIN"
  echo "Install it or update this script path."
  exit 1
fi

GSON_JAR="$(find "$HOME/.gradle" -type f -name "gson-*.jar" | head -n 1 || true)"
if [[ -z "$GSON_JAR" ]]; then
  echo "Could not find gson jar under ~/.gradle cache."
  echo "Run a Gradle sync first so dependencies are cached."
  exit 1
fi

cd "$REPO_ROOT"

"$JAVAC" -cp "$GSON_JAR" -d "$REPO_ROOT/devtools" "$REPO_ROOT/devtools/GenTagDigitron.java"
"$JAVA" -cp "$GSON_JAR:$REPO_ROOT/devtools" GenTagDigitron
