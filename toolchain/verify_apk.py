#!/usr/bin/env python3
"""verify_apk.py -- check a built APK for the failures no compiler can see.

    python3 toolchain/verify_apk.py APK --manifest ANDROIDMANIFEST.XML
                             [--allowlist FILE] [--baseline FILE] [--kind release|debug]

Checks:
1. Self-containment: DEX references under androidx/*, com/google/*, kotlin/*,
   kotlinx/*, org/jetbrains/* must be defined in the APK or excused in
   packaging-allowlist.txt / androidx-known-dangling.txt.
2. Dex count against declared minSdkVersion.
3. Manifest components declared inside <application> must exist in the DEX
   (or be explicitly excused in packaging-allowlist.txt).
4. Gutted vector drawables check.

Exit code: 0 = intact, 1 = problems (do not install), 2 = usage/IO error.
"""

import argparse
import os
import re
import struct
import subprocess
import sys
import zipfile

BASELINE_NAME = "toolchain/androidx-known-dangling.txt"
DEFAULT_PREFIXES = ("androidx/", "com/google/", "kotlin/", "kotlinx/", "org/jetbrains/")
ALLOW_SCOPES = ("both", "release", "debug")
COMPONENT_TAGS = ("application", "activity", "activity-alias", "service",
                  "receiver", "provider")


def _uleb128(buf, pos):
    result = shift = 0
    while True:
        byte = buf[pos]
        pos += 1
        result |= (byte & 0x7F) << shift
        if not byte & 0x80:
            return result, pos
        shift += 7


def _sleb128(buf, pos):
    result = shift = 0
    while True:
        byte = buf[pos]
        pos += 1
        result |= (byte & 0x7F) << shift
        shift += 7
        if not byte & 0x80:
            if shift < 32 and (byte & 0x40):
                result |= -(1 << shift)
            return result, pos


def verify_dex_code_items(blob, dex_name="classes.dex"):
    """Validate DEX checksum/SHA-1 and ART DexFileVerifier code_item stream + zero padding."""
    import hashlib
    import zlib
    expected_adler = struct.unpack_from("<I", blob, 8)[0]
    actual_adler = zlib.adler32(blob[12:]) & 0xFFFFFFFF
    if expected_adler != actual_adler:
        return "%s: Adler32 mismatch (header=0x%08x, actual=0x%08x)" % (dex_name, expected_adler, actual_adler)
    if bytes(blob[12:32]) != hashlib.sha1(blob[32:]).digest():
        return "%s: SHA-1 signature mismatch" % dex_name

    map_off = struct.unpack_from("<I", blob, 52)[0]
    map_size = struct.unpack_from("<I", blob, map_off)[0]
    code_entry = None
    for i in range(map_size):
        item_type, unused, count, off = struct.unpack_from("<HHII", blob, map_off + 4 + i * 12)
        if unused != 0:
            return "%s: non-zero map_item.unused 0x%04x at index %d" % (dex_name, unused, i)
        if item_type == 0x2001:  # kDexTypeCodeItem
            code_entry = (count, off)
    if not code_entry:
        return None
    count, ptr = code_entry
    for idx in range(count):
        aligned = (ptr + 3) & ~3
        for p in range(ptr, aligned):
            if blob[p] != 0:
                return "%s: non-zero alignment padding 0x%02x before code_item[%d] @ 0x%x" % (
                    dex_name, blob[p], idx, p)
        ptr = aligned
        if ptr + 16 > len(blob):
            return "%s: code_item[%d] @ 0x%x truncated" % (dex_name, idx, ptr)
        _regs, _ins, _outs, tries, _dbg, insns_sz = struct.unpack_from("<HHHHII", blob, ptr)
        insns_end = ptr + 16 + insns_sz * 2
        if insns_end > len(blob):
            return "%s: code_item[%d] @ 0x%x insns overflow (insns_sz=%d)" % (dex_name, idx, ptr, insns_sz)
        if tries > 0:
            if insns_sz & 1:
                pad_word = struct.unpack_from("<H", blob, insns_end)[0]
                if pad_word != 0:
                    return "%s: code_item[%d] @ 0x%x Non-zero padding: %04x" % (dex_name, idx, ptr, pad_word)
                insns_end += 2
            tries_base = insns_end
            tries_end = tries_base + tries * 8
            for t_idx in range(tries):
                start_addr, insn_count, _handler_off = struct.unpack_from("<IHH", blob, tries_base + t_idx * 8)
                if insn_count == 0 or start_addr + insn_count > insns_sz:
                    return "%s: code_item[%d] @ 0x%x invalid try_item[%d] [%d..%d) > %d" % (
                        dex_name, idx, ptr, t_idx, start_addr, start_addr + insn_count, insns_sz)
            hl_size, hl_ptr = _uleb128(blob, tries_end)
            for _ in range(hl_size):
                ch_size, hl_ptr = _sleb128(blob, hl_ptr)
                for _ in range(abs(ch_size)):
                    _, hl_ptr = _uleb128(blob, hl_ptr)
                    h_addr, hl_ptr = _uleb128(blob, hl_ptr)
                    if h_addr >= insns_sz:
                        return "%s: code_item[%d] @ 0x%x handler addr %d >= %d" % (dex_name, idx, ptr, h_addr, insns_sz)
                if ch_size <= 0:
                    ca_addr, hl_ptr = _uleb128(blob, hl_ptr)
                    if ca_addr >= insns_sz:
                        return "%s: code_item[%d] @ 0x%x catch_all addr %d >= %d" % (dex_name, idx, ptr, ca_addr, insns_sz)
            ptr = hl_ptr
        else:
            ptr = insns_end
    return None


def check_dex_integrity(apk, log):
    problems = 0
    total_code_items = 0
    with zipfile.ZipFile(apk) as z:
        dexes = sorted(n for n in z.namelist() if n.endswith(".dex"))
        for name in dexes:
            blob = z.read(name)
            err = verify_dex_code_items(blob, name)
            if err:
                log("    %s %s" % (red("FAIL"), err))
                problems += 1
            else:
                map_off = struct.unpack_from("<I", blob, 52)[0]
                map_size = struct.unpack_from("<I", blob, map_off)[0]
                for i in range(map_size):
                    t, _, sz, _ = struct.unpack_from("<HHII", blob, map_off + 4 + i * 12)
                    if t == 0x2001:
                        total_code_items += sz
    if problems == 0:
        log("    ok   ART DexFileVerifier check passed (%d code_items across %d dex files)"
            % (total_code_items, len(dexes)))
    return problems


def dex_types(blob):
    """(defined, referenced) type descriptors in one dex file."""
    string_ids_size, string_ids_off = struct.unpack_from("<II", blob, 56)
    type_ids_size, type_ids_off = struct.unpack_from("<II", blob, 64)
    class_defs_size, class_defs_off = struct.unpack_from("<II", blob, 96)

    strings = []
    for i in range(string_ids_size):
        off = struct.unpack_from("<I", blob, string_ids_off + 4 * i)[0]
        _, pos = _uleb128(blob, off)
        end = blob.index(b"\x00", pos)
        strings.append(blob[pos:end].decode("utf-8", "replace"))

    types = []
    for i in range(type_ids_size):
        idx = struct.unpack_from("<I", blob, type_ids_off + 4 * i)[0]
        types.append(strings[idx] if idx < len(strings) else "")

    referenced = {t for t in types if t.startswith("L") and t.endswith(";")}
    defined = set()
    for i in range(class_defs_size):
        idx = struct.unpack_from("<I", blob, class_defs_off + 32 * i)[0]
        if idx < len(types):
            defined.add(types[idx])
    return defined, referenced


def apk_type_tables(apk):
    with zipfile.ZipFile(apk) as z:
        dexes = sorted(n for n in z.namelist() if n.endswith(".dex"))
        defined, referenced = set(), set()
        for name in dexes:
            d, r = dex_types(z.read(name))
            defined |= {t[1:-1] for t in d}
            referenced |= {t[1:-1] for t in r}
    return dexes, defined, referenced


def _local(tag):
    return tag.rsplit("}", 1)[-1]


def manifest_components(manifest_path):
    """Fully-qualified class names inside <application> that the framework instantiates."""
    import xml.etree.ElementTree as ET
    android = "{http://schemas.android.com/apk/res/android}"
    tree = ET.parse(manifest_path)
    root = tree.getroot()
    package = root.get("package") or ""
    out = []

    def qualify(name):
        if not name:
            return None
        if name.startswith("."):
            return package + name
        if "." not in name:
            return package + "." + name
        return name

    for app_elem in root:
        if _local(app_elem.tag) != "application":
            continue
        for elem in app_elem.iter():
            if _local(elem.tag) not in COMPONENT_TAGS:
                continue
            for attr in ("name", "targetActivity"):
                fqcn = qualify(elem.get(android + attr))
                if fqcn:
                    out.append(fqcn)
    return sorted(set(out))


def read_allowlist(path):
    """{pattern: (scope, reason)} -- `pattern [both|release|debug] reason`."""
    entries = {}
    if not path or not os.path.isfile(path):
        return entries
    with open(path, encoding="utf-8") as fh:
        for line in fh:
            line = line.strip()
            if not line or line.startswith("#"):
                continue
            parts = line.split(None, 2)
            pattern = parts[0]
            scope = "both"
            reason = ""
            if len(parts) > 1:
                if parts[1] in ALLOW_SCOPES:
                    scope = parts[1]
                    reason = parts[2] if len(parts) > 2 else ""
                else:
                    reason = line[len(pattern):].strip()
            entries[pattern] = (scope, reason)
    return entries


def allowed(pattern, name):
    if pattern.endswith("/**"):
        return name.startswith(pattern[:-3])
    if pattern.endswith("/*"):
        rest = name[len(pattern) - 2:]
        return name.startswith(pattern[:-2]) and "/" not in rest
    return name == pattern


def check_self_contained(defined, referenced, allowlist, baseline, kind, log):
    allow = {p: v for p, v in allowlist.items()
             if kind is None or v[0] in ("both", kind)}
    base = {p: v for p, v in baseline.items()
            if kind is None or v[0] in ("both", kind)}
    undefined = [t for t in referenced if t.startswith(DEFAULT_PREFIXES)
                 and t not in defined]
    missing = sorted(t for t in undefined
                     if not any(allowed(p, t) for p in allow)
                     and not any(allowed(p, t) for p in base))
    used_base = {p for p in base if any(allowed(p, t) for t in undefined)}
    excused = sorted(t for t in undefined if t not in set(missing)
                     and not any(allowed(p, t) for p in allow))
    problems = 0
    if missing:
        log("    %s %d type(s) the dex names but the APK does not define:"
            % (red("FAIL"), len(missing)))
        for t in missing[:15]:
            log("        %s" % t)
        if len(missing) > 15:
            log("        ... and %d more" % (len(missing) - 15))
        log("        (a missing class is a NoClassDefFoundError on the code path that"
            " touches it: add the artifact, or declare it in packaging-allowlist.txt)")
        problems += 1
    else:
        log("    ok   self-containment check passed (%d defined types across DEX files)"
            % len(defined))
    if excused:
        log("    note %d type(s) excused by the toolchain baseline "
            "(%s): code that uses them fails at runtime" % (len(excused), BASELINE_NAME))
        for t in excused[:3]:
            log("         %s" % t)
        if len(excused) > 3:
            log("         ... and %d more" % (len(excused) - 3))
    stale_base = sorted(p for p in base if p not in used_base)
    if stale_base:
        log("    note %d baseline entr(y/ies) no longer fire: %s"
            % (len(stale_base), ", ".join(stale_base[:5])))
    return problems


def check_dex_count(dexes, min_sdk, log):
    if min_sdk is None:
        log("    minSdkVersion not read - dex count not checked against it")
        return 0
    if min_sdk < 21 and len(dexes) > 1:
        log("    %s minSdkVersion %d but the APK ships %d dex files (%s):"
            % (red("FAIL"), min_sdk, len(dexes), ", ".join(dexes)))
        return 1
    log("    ok   minSdkVersion %d, %d dex file(s) - loadable on the declared floor"
        % (min_sdk, len(dexes)))
    return 0


def check_components(manifest_path, defined, allowlist, kind, log):
    if not manifest_path or not os.path.isfile(manifest_path):
        log("    manifest not given - component check skipped")
        return 0
    allow = {p: v for p, v in allowlist.items()
             if kind is None or v[0] in ("both", kind)}
    comps = manifest_components(manifest_path)
    missing = [c for c in comps
               if c.replace(".", "/") not in defined
               and not any(allowed(p, c.replace(".", "/")) for p in allow)]
    if missing:
        log("    %s %d manifest component(s) not in the dex: %s"
            % (red("FAIL"), len(missing), ", ".join(missing)))
        return 1
    log("    ok   %d manifest components verified in the dex"
        % len(comps))
    return 0


def check_vectors(apk, log):
    with zipfile.ZipFile(apk) as z:
        names = set(z.namelist())
        base_re = re.compile(r"^res/drawable/([^/]+)\.xml$")
        problems = 0
        checked = 0
        for name in sorted(names):
            m = base_re.match(name)
            if not m:
                continue
            stem = m.group(1)
            variants = [n for n in names
                        if re.match(r"^res/drawable-[^/]+/%s\.xml$" % re.escape(stem), n)]
            if not variants:
                continue
            base = z.read(name).decode("utf-8", "ignore")
            if "<vector" not in base or "viewportWidth" in base:
                continue
            gutted_variant = any("viewportWidth" in z.read(v).decode("utf-8", "ignore")
                                 for v in variants)
            checked += 1
            if gutted_variant:
                log("    %s %s lost its vector attributes to %s" % (red("FAIL"), name, variants[0]))
                problems += 1
        if checked and not problems:
            log("    ok   %d versioned drawable(s) checked, no gutted vector base"
                % checked)
        elif not checked:
            log("    ok   no versioned vector drawables in the APK")
    return problems


def declared_debuggable(apk, aapt2):
    try:
        out = subprocess.run([aapt2, "dump", "xmltree", "--file", "AndroidManifest.xml", apk],
                             capture_output=True, text=True).stdout
    except OSError:
        return None
    if "debuggable" not in out:
        return False
    return bool(re.search(r"debuggable\(0x[0-9a-f]+\)=\(type 0x12\)0x0*1", out))


def declared_min_sdk(apk, aapt2):
    try:
        out = subprocess.run([aapt2, "dump", "badging", apk],
                             capture_output=True, text=True).stdout
    except OSError:
        return None
    m = re.search(r"sdkVersion:'(\d+)'", out)
    return int(m.group(1)) if m else None


def red(text):
    return "\033[31m%s\033[0m" % text


def find_aapt2(explicit):
    if explicit:
        return explicit
    here = os.path.dirname(os.path.abspath(__file__))
    for cand in (os.environ.get("AAPT2", ""), os.path.join(here, "vendor", "aapt2")):
        if cand and os.path.isfile(cand):
            return cand
    return "aapt2"


def main(argv=None):
    ap = argparse.ArgumentParser(description=__doc__.splitlines()[0])
    ap.add_argument("apk")
    ap.add_argument("--manifest", default="")
    ap.add_argument("--allowlist", default="")
    ap.add_argument("--baseline", action="append", default=[], metavar="FILE")
    ap.add_argument("--kind", choices=ALLOW_SCOPES, default=None)
    ap.add_argument("--aapt2", default="")
    args = ap.parse_args(argv)

    if not os.path.isfile(args.apk):
        print("no such APK: %s" % args.apk, file=sys.stderr)
        return 2

    log = print
    aapt2 = find_aapt2(args.aapt2)
    kind = args.kind
    if kind is None:
        debuggable = declared_debuggable(args.apk, aapt2)
        kind = None if debuggable is None else ("debug" if debuggable else "release")
    with zipfile.ZipFile(args.apk) as z:
        entries = z.namelist()
    dexes = sorted(n for n in entries if n.endswith(".dex"))
    if not dexes:
        log("    %s no .dex in %s" % (red("FAIL"), args.apk))
        return 1

    log("    %s: %d dex, %d entries" % (args.apk, len(dexes), len(entries)))
    dexes, defined, referenced = apk_type_tables(args.apk)
    allowlist = read_allowlist(args.allowlist)
    baseline = {}
    for path in args.baseline:
        baseline.update(read_allowlist(path))
    problems = check_dex_integrity(args.apk, log)
    problems += check_self_contained(defined, referenced, allowlist, baseline, kind, log)
    problems += check_components(args.manifest, defined, allowlist, kind, log)
    problems += check_dex_count(dexes, declared_min_sdk(args.apk, aapt2), log)
    problems += check_vectors(args.apk, log)

    if problems:
        print("\033[31mAPK VERIFY FAILED\033[0m (%d problem(s)) - do not install or publish"
              % problems)
        return 1
    print("    \033[32mok\033[0m  APK verify passed: self-contained, components present, "
          "floor consistent")
    return 0


if __name__ == "__main__":
    sys.exit(main())
