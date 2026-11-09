#!/usr/bin/env bash
# publish-apk.sh -- publish the built debug APK to the branch without tracking APK history.
#
#   bash publish-apk.sh [--debug-apk FILE] [--branch BRANCH] [--remote origin] [--orphan] [--no-push]
#
# By default, publishes to the current working branch:
#   - All project/source files remain tracked in Git as normal.
#   - *.apk files are ignored in .gitignore and untracked in the local index/source commits.
#   - The synthetic publish commit attaches MovieBox-debug.apk (no release APK) and README.md
#     at the tip of the remote branch on top of the latest pure-source commit, replacing any
#     prior [apk-publish] tip commit so APK binary blobs never accumulate in commit history.
#   - Pass --orphan (or --branch apk) for a single-commit parentless branch containing only
#     MovieBox-debug.apk and README.md.
set -euo pipefail

HERE="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$HERE"

CURRENT_BRANCH="$(git symbolic-ref --quiet --short HEAD)" || {
  echo "refusing to publish from a detached HEAD; use the working source branch" >&2
  exit 1
}
BRANCH="$CURRENT_BRANCH"
REMOTE="origin"
DEBUG_APK="app/build/outputs/apk/debug/app-debug.apk"
DEBUG_NAME="MovieBox-debug.apk"
ORPHAN=0
PUSH=1

while [ $# -gt 0 ]; do
  case "$1" in
    --debug-apk|--apk) DEBUG_APK="$2"; shift 2 ;;
    --branch)
      BRANCH="$2"
      [ "$BRANCH" = "apk" ] && ORPHAN=1
      shift 2
      ;;
    --orphan) ORPHAN=1; shift ;;
    --remote) REMOTE="$2"; shift 2 ;;
    --name) DEBUG_NAME="$2"; shift 2 ;;
    --no-push) PUSH=0; shift ;;
    -h|--help) sed -n '2,15p' "$0"; exit 0 ;;
    *) echo "unknown option: $1" >&2; exit 2 ;;
  esac
done

[ -s "$DEBUG_APK" ] || {
  echo "no debug APK at $DEBUG_APK -- build it first:" >&2
  echo "  bash build.sh" >&2
  exit 1
}

# Publish only committed source. Otherwise the APK can silently differ from its reported source revision.
if [ -n "$(git status --porcelain --untracked-files=normal)" ]; then
  echo "refusing to publish: commit source changes first (do not add ignored APK files)" >&2
  exit 1
fi

# Snapshot the remote tip before verification/upload. A concurrent update must never be overwritten.
EXPECTED_REMOTE=""
if [ "$PUSH" = "1" ]; then
  REMOTE_REF="$(git ls-remote --heads "$REMOTE" "refs/heads/$BRANCH")"
  EXPECTED_REMOTE="$(printf '%s' "$REMOTE_REF" | cut -f1)"
fi

VENDOR="${ANDROID_VENDOR:-/tmp/ghosthand-tools/vendor}"
JAVA=""
[ -x "$VENDOR/jre/bin/java" ] && JAVA="$VENDOR/jre/bin/java"
APKSIGNER="$VENDOR/apksigner.jar"
AAPT2="$VENDOR/aapt2"

# ---------------------------------------------------------------- sanity checks
if ! AAPT2="$AAPT2" python3 "$HERE/toolchain/verify_apk.py" "$DEBUG_APK" \
     --manifest "$HERE/app/src/main/AndroidManifest.xml" \
     --allowlist "$HERE/app/packaging-allowlist.txt" \
     --baseline "$HERE/toolchain/androidx-known-dangling.txt" \
     --kind debug; then
  echo "refusing to publish: $DEBUG_APK failed verify_apk.py" >&2
  exit 1
fi

signer_cert() {
  [ -n "$JAVA" ] && [ -s "$APKSIGNER" ] || return 0
  "$JAVA" --enable-native-access=ALL-UNNAMED -jar "$APKSIGNER" verify --print-certs "$1" 2>/dev/null \
    | sed -n 's/^Signer #1 certificate SHA-256 digest: //p'
}
signer_dn() {
  [ -n "$JAVA" ] && [ -s "$APKSIGNER" ] || return 0
  "$JAVA" --enable-native-access=ALL-UNNAMED -jar "$APKSIGNER" verify --print-certs "$1" 2>/dev/null \
    | sed -n 's/^Signer #1 certificate DN: //p'
}

if [ -n "$JAVA" ] && [ -s "$APKSIGNER" ]; then
  if ! "$JAVA" --enable-native-access=ALL-UNNAMED -jar "$APKSIGNER" verify "$DEBUG_APK" >/dev/null 2>&1; then
    echo "refusing to publish: $DEBUG_APK is not a validly signed APK" >&2
    exit 1
  fi
  SIGNER="$(signer_dn "$DEBUG_APK")"
  CERT_SHA256="$(signer_cert "$DEBUG_APK")"
else
  SIGNER="(apksigner not installed - signature not re-checked)"
  CERT_SHA256="unknown"
fi

badging()  { "$AAPT2" dump badging "$1" 2>/dev/null || true; }
pkg_line() { badging "$1" | sed -n '1p'; }
pkg_name() { pkg_line "$1" | sed -n "s/^package: name='\([^']*\)'.*/\1/p"; }
pkg_code() { pkg_line "$1" | sed -n "s/^package: name='[^']*' versionCode='\([^']*\)'.*/\1/p"; }
pkg_ver()  { pkg_line "$1" | sed -n "s/.*versionName='\([^']*\)'.*/\1/p"; }
min_sdk()  { badging "$1" | sed -n "s/^sdkVersion:'\([0-9]*\)'.*/\1/p"; }

PKG_NAME="$(pkg_name "$DEBUG_APK")"
PKG_CODE="$(pkg_code "$DEBUG_APK")"
PKG_VER="$(pkg_ver "$DEBUG_APK")"
MIN_SDK="$(min_sdk "$DEBUG_APK")"

sha256_of() { sha256sum "$1" | awk '{print $1}'; }
size_of()   { du -h "$1" | cut -f1; }

DEBUG_SHA256="$(sha256_of "$DEBUG_APK")"
DEBUG_SIZE="$(size_of "$DEBUG_APK")"

# Peel back any prior [apk-publish] synthetic commit so APK blobs never accumulate in history.
BASE_COMMIT="$(git rev-parse HEAD)"
if git log -1 --pretty=%B "$BASE_COMMIT" 2>/dev/null | grep -q '\[apk-publish\]'; then
  if git rev-parse --verify "${BASE_COMMIT}^" >/dev/null 2>&1; then
    BASE_COMMIT="$(git rev-parse "${BASE_COMMIT}^")"
  fi
fi

if [ "$ORPHAN" != "1" ]; then
  # A source commit made on top of an artifact tip would retain old binary builds forever.
  if [ -n "$(git rev-list "$BASE_COMMIT" -- "$DEBUG_NAME")" ]; then
    echo "refusing to publish: $DEBUG_NAME is already in source ancestry" >&2
    echo "Keep source commits on the source parent of [apk-publish], not on the artifact commit." >&2
    exit 1
  fi
  if [ -n "$EXPECTED_REMOTE" ]; then
    if ! git cat-file -e "$EXPECTED_REMOTE^{commit}" 2>/dev/null; then
      git fetch --no-tags --filter=blob:none "$REMOTE" "$EXPECTED_REMOTE"
    fi
    if ! git merge-base --is-ancestor "$EXPECTED_REMOTE" "$BASE_COMMIT"; then
      REMOTE_SUBJECT="$(git log -1 --format=%s "$EXPECTED_REMOTE")"
      REMOTE_PARENT="$(git log -1 --format=%P "$EXPECTED_REMOTE")"
      if [[ "$REMOTE_SUBJECT" != *"[apk-publish]" ]] || [ -z "$REMOTE_PARENT" ] \
          || [[ "$REMOTE_PARENT" == *" "* ]] \
          || ! git merge-base --is-ancestor "$REMOTE_PARENT" "$BASE_COMMIT"; then
        echo "refusing to replace remote source changes; fetch and reconcile them first" >&2
        exit 1
      fi
      REMOTE_DELTA="$(git diff --name-only "$REMOTE_PARENT" "$EXPECTED_REMOTE")"
      while IFS= read -r changed; do
        case "$changed" in
          "$DEBUG_NAME"|README.md|"") ;;
          *) echo "refusing to replace a publish tip containing source changes: $changed" >&2; exit 1 ;;
        esac
      done <<< "$REMOTE_DELTA"
    fi
  fi
fi

SOURCE_REV="$(git rev-parse --short "$BASE_COMMIT" 2>/dev/null || echo unknown)"
SOURCE_DESC="$(git log -1 --pretty=%s "$BASE_COMMIT" 2>/dev/null || echo unknown)"
STAMP="$(date -u '+%Y-%m-%d %H:%M UTC')"

# ------------------------------------------------------------- build the commit
# Store the ~58 MB APK blob in a temporary object directory in /tmp (linked to
# the repo's object store via GIT_ALTERNATE_OBJECT_DIRECTORIES) so .git/objects
# inside the working tree stays small and well within the 128 MB snapshot budget.
REAL_OBJ_DIR="$(cd "$(git rev-parse --git-path objects)" && pwd)"
TMP_OBJ_DIR="$(mktemp -d /tmp/moviebox-apk-objs.XXXXXX)"
README_FILE="$(mktemp)"
TREE_INPUT="$(mktemp)"
trap 'rm -rf "$README_FILE" "$TREE_INPUT" "$TMP_OBJ_DIR"' EXIT
export GIT_ALTERNATE_OBJECT_DIRECTORIES="$REAL_OBJ_DIR"
export GIT_OBJECT_DIRECTORY="$TMP_OBJ_DIR"

DEBUG_BLOB="$(git hash-object -w "$DEBUG_APK")"
cat > "$README_FILE" <<EOF
# MovieBox - debug build artifact & decompiled source

This branch carries the decompiled & recompilable MovieBox source tree alongside the
rebuilt debug APK (\`$DEBUG_NAME\`, no release APK).

- **Source & build files** are tracked normally in Git commits.
- **APK files (\`*.apk\`)** are ignored in \`.gitignore\` and never tracked in source commits;
  \`publish-apk.sh\` attaches \`$DEBUG_NAME\` only to the replaceable tip publish commit so
  binary APK blobs never accumulate in commit history.

| File | Size | Package | Version | Runs on | What it is | SHA-256 |
|---|---|---|---|---|---|---|
| \`$DEBUG_NAME\` | $DEBUG_SIZE | \`$PKG_NAME\` | \`$PKG_VER\` (\`$PKG_CODE\`) | Android ${MIN_SDK}+ | **debug**, rebuilt from decompiled source, 10 dex files | \`$DEBUG_SHA256\` |

## Install

\`\`\`bash
git fetch origin $BRANCH
git show FETCH_HEAD:$DEBUG_NAME > $DEBUG_NAME

adb install -r $DEBUG_NAME
\`\`\`

Every build is signed with the same key (\`keystore/damjay_debug.keystore\`, SHA-256
\`$CERT_SHA256\`), so a new debug APK installs straight over the previous one without
uninstalling or losing app data.

## Build it yourself

\`\`\`bash
bash build.sh                  # compile source, run tests, and build the signed debug APK
bash build.sh --publish        # build debug APK and publish to this branch
\`\`\`

| | |
|---|---|
| Built | $STAMP |
| Source | \`$SOURCE_REV\` - $SOURCE_DESC |
| Signer | $SIGNER |
EOF
README_BLOB="$(git hash-object -w "$README_FILE")"

if [ "$ORPHAN" = "1" ]; then
  printf '100644 blob %s\t%s\n100644 blob %s\tREADME.md\n' \
    "$DEBUG_BLOB" "$DEBUG_NAME" "$README_BLOB" > "$TREE_INPUT"
else
  # Preserve all tracked non-APK files from BASE_COMMIT and inject MovieBox-debug.apk + README.md.
  git ls-tree "$BASE_COMMIT" | awk -F'\t' '$2 !~ /\.apk$/ && $2 != "README.md" {print $0}' > "$TREE_INPUT"
  printf '100644 blob %s\t%s\n100644 blob %s\tREADME.md\n' \
    "$DEBUG_BLOB" "$DEBUG_NAME" "$README_BLOB" >> "$TREE_INPUT"
fi

TREE="$(git mktree < "$TREE_INPUT")"

COMMIT_MSG="MovieBox $DEBUG_NAME @ $SOURCE_REV [apk-publish]

debug:  $DEBUG_SIZE
debug sha256: $DEBUG_SHA256
signed: $SIGNER
built:  $STAMP

Synthetic APK publish commit: all source/project files are tracked in parent
commits while *.apk files are untracked in source history and attached only at
the replaceable tip commit. Only the debug APK is included (signed with
keystore/damjay_debug.keystore)."

if [ "$ORPHAN" = "1" ]; then
  COMMIT="$(git commit-tree "$TREE" -m "$COMMIT_MSG")"
else
  COMMIT="$(git commit-tree "$TREE" -p "$BASE_COMMIT" -m "$COMMIT_MSG")"
fi

echo "debug  : $DEBUG_APK ($DEBUG_SIZE)"
echo "sha256 : $DEBUG_SHA256"
echo "base   : $BASE_COMMIT"
echo "commit : $COMMIT"

if [ "$PUSH" = "1" ]; then
  # Push updates remote-tracking refs too. Retain their tiny commit/tree/README objects,
  # but promise the large APK from the remote so cleaning /tmp does not leave broken refs
  # or accumulate ~58 MB APK blobs in the local source object store.
  git config "remote.$REMOTE.promisor" true
  git config "remote.$REMOTE.partialclonefilter" blob:none
  mkdir -p "$REAL_OBJ_DIR/pack"
  # Write the metadata pack in the repository object directory while reading the
  # temporary APK/README/tree objects from their alternate store. This avoids a
  # cross-device rename when /tmp and the checkout use different filesystems.
  META_PACK="$(printf '%s\n' "$COMMIT" "$TREE" "$README_BLOB" | \
    GIT_OBJECT_DIRECTORY="$REAL_OBJ_DIR" GIT_ALTERNATE_OBJECT_DIRECTORIES="$TMP_OBJ_DIR:$REAL_OBJ_DIR" \
    git pack-objects "$REAL_OBJ_DIR/pack/pack")"
  : > "$REAL_OBJ_DIR/pack/pack-$META_PACK.promisor"
  echo "pushing -> $REMOTE $BRANCH (lease-checked replacement of the prior [apk-publish] tip)"
  git push --force-with-lease="refs/heads/$BRANCH:$EXPECTED_REMOTE" "$REMOTE" "$COMMIT:refs/heads/$BRANCH"
  echo
  echo "Published $DEBUG_NAME to $REMOTE/$BRANCH without tracking *.apk in local working tree."
else
  echo "(not pushed; --no-push was given)"
fi
