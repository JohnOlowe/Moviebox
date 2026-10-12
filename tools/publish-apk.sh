#!/usr/bin/env bash
# publish-apk.sh -- publish the debug APK to a branch that never accumulates history.
#
#   bash tools/publish-apk.sh APK_FILE [--branch apk] [--remote origin]
#                            [--name MovieBox-debug.apk] [--no-push]
#
# WHY A SEPARATE BRANCH
# ---------------------
# The APK is ~60 MB and changes on every build. Committing it to the source branch
# would add a new blob to history on every push, so a clone would hand you every APK
# ever built. Binary blobs do not delta-compress the way source does, so that grows
# without bound. Instead the APK lives on its own branch, and each publish REPLACES
# that branch with a single parentless commit:
#
#     apk:                 *        <- always exactly one commit, one APK
#     arena/...-moviebox:  *---*---*  <- source history, never a binary
#
# HOW IT WORKS WITHOUT SWITCHING BRANCHES
# ---------------------------------------
# git plumbing writes the commit object directly - no checkout, no working-tree
# change, nothing to stash (the same approach GhostHand's publish-apk.sh uses):
#   hash-object -w   store the APK and the README as blobs
#   mktree           build a tree from "mode sha path" lines
#   commit-tree      make a commit with NO parent - that is what makes it orphan
#   push --force     point the remote branch at it, discarding the previous commit
#
# DEBUG ONLY
# ----------
# This script publishes debug builds and refuses anything else: it checks that the
# manifest says android:debuggable="true" and that the APK verifies, and stops if
# either is untrue. A release build is never published from here.
set -euo pipefail

HERE="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
GH_TOOLS="${GH_TOOLS:-/tmp/gh-tools}"
JAVA="$GH_TOOLS/vendor/jre/bin/java"
AAPT2="$GH_TOOLS/vendor/aapt2"
APKSIGNER="$GH_TOOLS/vendor/apksigner.jar"

APK=""
BRANCH="apk"
REMOTE="origin"
NAME="MovieBox-debug.apk"
PUSH=1
while [ $# -gt 0 ]; do
  case "$1" in
    --branch) BRANCH="$2"; shift 2 ;;
    --remote) REMOTE="$2"; shift 2 ;;
    --name)   NAME="$2"; shift 2 ;;
    --no-push) PUSH=0; shift ;;
    -h|--help) sed -n '2,30p' "$0"; exit 0 ;;
    *) if [ -z "$APK" ]; then APK="$1"; else echo "unexpected argument: $1" >&2; exit 2; fi; shift ;;
  esac
done
[ -n "$APK" ] || { echo "usage: bash tools/publish-apk.sh APK_FILE [--branch apk] [--no-push]" >&2; exit 2; }
[ -f "$APK" ] || { echo "no such APK: $APK" >&2; exit 1; }

# --- it must be a debug build, and it must be signed --------------------------
BADGING="$("$AAPT2" dump badging "$APK" 2>/dev/null || true)"
[ -n "$BADGING" ] || { echo "cannot read $APK as an APK" >&2; exit 1; }
if ! printf '%s\n' "$BADGING" | grep -qx "application-debuggable"; then
  echo "refusing to publish: $APK is not android:debuggable - this branch is debug-only" >&2
  exit 1
fi
if ! "$JAVA" -jar "$APKSIGNER" verify "$APK" >/dev/null 2>&1; then
  echo "refusing to publish: $APK does not verify" >&2
  exit 1
fi

pkg_name()  { printf '%s\n' "$BADGING" | sed -n "s/^package: name='\([^']*\)'.*/\1/p" | head -1; }
pkg_code()  { printf '%s\n' "$BADGING" | sed -n "s/^package:.*versionCode='\([^']*\)'.*/\1/p" | head -1; }
pkg_ver()   { printf '%s\n' "$BADGING" | sed -n "s/^package:.*versionName='\([^']*\)'.*/\1/p" | head -1; }
min_sdk()   { printf '%s\n' "$BADGING" | sed -n "s/^sdkVersion:'\([^']*\)'.*/\1/p" | head -1; }
tgt_sdk()   { printf '%s\n' "$BADGING" | sed -n "s/^targetSdkVersion:'\([^']*\)'.*/\1/p" | head -1; }

SHA256="$(sha256sum "$APK" | awk '{print $1}')"
BYTES="$(stat -c%s "$APK")"
SIZE="$(du -h "$APK" | cut -f1)"
CERT="$("$JAVA" -jar "$APKSIGNER" verify --print-certs "$APK" 2>/dev/null \
        | sed -n 's/^Signer #1 certificate DN: //p' | head -1)"
CERT_SHA="$("$JAVA" -jar "$APKSIGNER" verify --print-certs "$APK" 2>/dev/null \
        | sed -n 's/^Signer #1 certificate SHA-256 digest: //p' | head -1)"
STAMP="$(date -u '+%Y-%m-%d %H:%M UTC')"
cd "$HERE/.."
SOURCE_REV="$(git rev-parse --short HEAD 2>/dev/null || echo unknown)"
SOURCE_DESC="$(git log -1 --pretty=%s 2>/dev/null || echo unknown)"
SOURCE_BRANCH="$(git rev-parse --abbrev-ref HEAD 2>/dev/null || echo unknown)"

# --- the README that ships on the branch -------------------------------------
README_FILE="$(mktemp)"
trap 'rm -f "$README_FILE"' EXIT
cat > "$README_FILE" <<EOF
# MovieBox - build artifact (generated, do not edit)

This branch exists only to hand out one APK. It is **replaced on every publish**, so
it always has exactly **one commit** and exactly **one file**. That is deliberate:
build output must not accumulate in the source history, or every clone would drag
along every APK ever built.

| File | Size | Package | versionCode | SHA-256 |
|---|---|---|---|---|
| \`$NAME\` | $SIZE | \`$(pkg_name)\` | \`$(pkg_code)\` (\`$(pkg_ver)\`) | \`$SHA256\` |

**This is a debug build.** \`android:debuggable="true"\`. The rebuild renames nothing and
removes nothing, so a stack trace names the classes the app actually ships with - which
are obfuscated by their authors, because that is how the original arrives here.

Signed with GhostHand's stable key (\`keystore/damjay_debug.keystore\`,
\`O=Photo Triage, CN=Photo Triage Stable Key\`), so a new build **installs straight over
the previous one** - no uninstalling, no lost settings.

It will \*not\* install over a copy of \`MovieBox_signed2.apk\`, and that is worth knowing
before you try: the APK you were given is signed with the generic Android **debug** key
(\`EMAILADDRESS=android@android.com, CN=Android, O=Android\`, SHA-1
\`61:ED:37:7E…\`), i.e. it is itself a re-signed build, not a vendor release. Different
signature, so Android will demand \`adb uninstall\` first. Your save data is then gone
unless the app keeps it in shared storage.

## Install

\`\`\`bash
git fetch origin $BRANCH
git show FETCH_HEAD:$NAME > $NAME
adb install -r $NAME
\`\`\`

Signed with the same stable key as every other build here (GhostHand's
\`keystore/damjay_debug.keystore\`), so a new build **installs straight over the
previous one** - no uninstalling, no lost settings. It will \*not\* install over a copy
of the original \`MovieBox_signed2.apk\`, which carries a different signature.

## What it is

MovieBox (\`com.community.oneroon\`) decoded with Apktool 3.0.3 and rebuilt from its
own smali. The code and the resource table are rebuilt from the decode; every
resource keeps its original numeric id, so nothing that depends on a resource
lookup shifts underneath the app. It declares Android $(min_sdk)+ (targets $(tgt_sdk)).

Rebuild it yourself:

\`\`\`bash
bash tools/bootstrap-tools.sh
bash tools/repack-debug.sh MovieBox_signed2.apk MovieBox-debug.apk
bash tools/verify-apk.sh  MovieBox_signed2.apk MovieBox-debug.apk
\`\`\`

To change behaviour, decode once, edit smali, and build from that tree:

\`\`\`bash
bash tools/apktool-decode.sh MovieBox_signed2.apk tree
\$EDITOR tree/smali_classes*/com/transsion/.../Something.smali
bash tools/repack-debug.sh MovieBox_signed2.apk MovieBox-debug.apk --tree tree
\`\`\`

| | |
|---|---|
| Built | $STAMP |
| Source | \`$SOURCE_REV\` on \`$SOURCE_BRANCH\` - $SOURCE_DESC |
| Size | $SIZE ($BYTES bytes) |
| Signer | $CERT |
| Cert SHA-256 | \`$CERT_SHA\` |
EOF

# --- write the branch with plumbing (no checkout, no branch switch) -----------
APK_BLOB="$(git hash-object -w "$APK")"
README_BLOB="$(git hash-object -w "$README_FILE")"
TREE="$(printf '100644 blob %s\t%s\n100644 blob %s\tREADME.md\n' \
          "$APK_BLOB" "$NAME" "$README_BLOB" | git mktree)"

COMMIT_MSG="MovieBox debug APK $(pkg_ver) ($(pkg_code))

package: $(pkg_name)
size:    $SIZE ($BYTES bytes)
sha256:  $SHA256
signed:  $CERT
source:  $SOURCE_REV ($SOURCE_BRANCH)
built:   $STAMP

Debug build, rebuilt from the decoded smali with Apktool 3.0.3. Single-commit
branch: each publish replaces the previous one on purpose, so the repository never
accumulates build output in its history."

# No -p argument: that is what makes the commit parentless, so the branch is exactly
# one commit deep however many times it is published.
COMMIT="$(git commit-tree "$TREE" -m "$COMMIT_MSG")"

echo "apk     : $APK ($SIZE, sha256 ${SHA256:0:16}...)"
echo "package : $(pkg_name) $(pkg_ver) ($(pkg_code))"
echo "signer  : $CERT"
echo "commit  : $COMMIT"

if [ "$PUSH" = 1 ]; then
  echo "pushing -> $REMOTE $BRANCH (force: replaces the previous artifact commit)"
  git push --force "$REMOTE" "$COMMIT:refs/heads/$BRANCH"
  echo
  echo "The branch now holds exactly one commit:"
  git ls-tree -r --long "$COMMIT"
else
  echo "(not pushed; --no-push was given)"
fi
