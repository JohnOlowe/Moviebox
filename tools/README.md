# tools

The scripts that produced `../decompiled/`, and that can rebuild the toolchain from
an empty machine. Nothing binary is stored here - the tools are fetched or compiled
on demand, so a wiped scratch directory costs you a re-download, not the workflow.

| Script | What it does |
|---|---|
| `bootstrap-tools.sh` | Fetches/builds everything into `/tmp/gh-tools` (default): JRE + ECJ + Apktool + aapt2 via GhostHand's `toolchain/setup.sh`, JADX from a SHA-512-pinned npm tarball, CFR 0.152 compiled from its upstream tag, Enjarify for dex→class, and the shared signing key. Re-runnable; existing pieces are kept. |
| `decompile.sh` | `bash tools/decompile.sh APK OUT_DIR [--all]` - reproduces `OUT_DIR/jadx` and `OUT_DIR/cfr`. Bootstraps the toolchain first if it is missing. |
| `dexscan.py` | Minimal dex reader: `python3 tools/dexscan.py classes*.dex` prints dex version, class counts and a package histogram. Handy for deciding what counts as first-party in a new APK. |

## Where the tools come from

GhostHand's `arena/01a0d3a8-ghosthand` branch (commit `6301473`, "Add ephemeral
JADX, Apktool, and CFR workflow") is the authority: its `REVERSE-TOOLS.md`
documents the version pins and the sandbox reasoning behind them, and
`toolchain/setup.sh` does the JRE/ECJ/Apktool/aapt2 work. `bootstrap-tools.sh`
clones that branch and reuses it rather than duplicating the logic.

The two additions here are Enjarify (`google/enjarify`), which supplies the
DEX→JVM-bytecode conversion CFR requires - CFR cannot read dex, and no dex2jar
package is reachable from this sandbox - and the keystore, which comes from
GhostHand's `arena/01a0d380-ghosthand` branch (see `keystore/README.md`).

## Network

`github.com`, `registry.npmjs.org`, `pypi.org`, `files.pythonhosted.org`. No Maven,
no Gradle, no Android SDK, no root.
