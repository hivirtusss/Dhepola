#!/usr/bin/env bash
# Bundles APK + Hindi setup guide (not Magisk — apka APK hi background handle karega).
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
OUT_DIR="$ROOT/packaging/out"
APK="$ROOT/app/build/outputs/apk/debug/app-debug.apk"
ZIP="$OUT_DIR/app-background-setup.zip"

mkdir -p "$OUT_DIR"
if [[ ! -f "$APK" ]]; then
  echo "Pehle: cd $ROOT && ./gradlew assembleDebug"
  exit 1
fi

cp "$APK" "$OUT_DIR/app-debug.apk"
cp "$ROOT/packaging/PHONE-SETUP-HI.md" "$OUT_DIR/README-PHONE-SETUP-HI.md"
rm -f "$ZIP"
(cd "$OUT_DIR" && zip -9 -j app-background-setup.zip app-debug.apk README-PHONE-SETUP-HI.md)

echo "Created: $ZIP"