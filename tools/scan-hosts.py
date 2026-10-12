#!/usr/bin/env python3
"""scan-hosts.py -- inventory the network endpoints named in the decompiled trees.

    python3 tools/scan-hosts.py [--urls] [--trees jadx,apktool] [--md]
    python3 tools/scan-hosts.py --native MovieBox_signed2.apk [--md]

Prints every hostname the app's own code names as a URL, most-referenced first,
split into the vendor's own domains and everything else. `--md` emits a markdown
table instead of plain text.

What it does and does not see:

  * It reads `decompiled/jadx/sources` and `decompiled/apktool/smali`, i.e. the
    first-party packages only - third-party library endpoints are not in those
    trees, and library endpoints are not the app's business anyway.
  * It matches `http://`, `https://`, `ws://`, `wss://` literals. Hosts that are
    assembled at runtime (base URL + path, or fetched from config) will not appear.

`--native APK` instead scans the `.so` files inside an APK for host[:path] strings.
That finds endpoints the Java side never mentions - SDK configuration, licence and
telemetry URLs - but a compiled library can also build URLs from fragments, so it
is a floor too. Watch real DNS if you want the ceiling.

That limitation is the point of the `--urls` output being short: it is a floor, not
a ceiling. To see what the app *actually* contacts, watch DNS (see
`analysis/network-hosts.md`) rather than reading strings.
"""
import argparse
import collections
import os
import re
import sys
from urllib.parse import urlsplit

SCHEME_RE = re.compile(r'(?i)\b((?:https?|wss?|ftp)://[^\s"\'<>\\)\]}]+)')
# Who is who. "App" is MovieBox's own identity; "partner" is the Transsion/PalmPlay
# platform this build ships inside, plus the SDK vendors (Alibaba's media SDK) and the
# payment provider. Everything else is Google/Apple/NTP-style infrastructure or noise.
APP = ('moviebox', 'mvbrowse', 'aoneroom', 'oneroon')
PARTNER = ('transsion', 'transsnet', 'tecno', 'itel', 'infinix', 'palmplaystore', 'palmplay',
           'twibida', 'shalltry', 'hakunaymatata', 'ahagamecenter', 'paynicorn', 'cbiexpress',
           'aliyuncs', 'aliyun', 'alidns', 'bytedance', 'ucweb', 'taobao')
NOISE = ('w3.org', 'apache.org', 'json-schema', 'schemas.android.com', 'xmlpull.org',
         'slf4j.org', 'ietf.org', 'opensource.org', 'gnu.org', 'creativecommons.org',
         'example.com', 'kotlinlang.org', 'oracle.com', 'fasterxml.com')

TREES = {'jadx': ('decompiled/jadx/sources', ('.java',)),
         'apktool': ('decompiled/apktool/smali', ('.smali',))}


def collect_native(apk):
    """Scan lib/*.so inside an APK for host[:port][/path] strings."""
    import zipfile
    pair_re = re.compile(
        r'(?i)([a-z0-9](?:[a-z0-9-]{0,61}[a-z0-9])?(?:\.[a-z0-9](?:[a-z0-9-]{0,61}[a-z0-9])?)+'
        r'\.(?:com|net|org|io|cn|ng|tv|xyz|top|cc|me|app|dev|cloud|site|online|live|link|vip|pro|'
        r'shop|tech|co|jp|kr|ru|de|us|uk))(?::\d+)?(/[A-Za-z0-9._~/?=&%{}:-]*)?')
    pairs = collections.Counter()
    with zipfile.ZipFile(apk) as z:
        for name in z.namelist():
            if not (name.startswith('lib/') and name.endswith('.so')):
                continue
            blob = z.read(name).decode('latin-1')
            for m in pair_re.finditer(blob):
                pairs[(m.group(1).lower(), (m.group(2) or ''))] += 1
    return pairs


def collect(trees):
    urls = collections.Counter()
    hosts = collections.Counter()
    for name in trees:
        root, suffixes = TREES[name]
        if not os.path.isdir(root):
            print(f"warning: {root} is missing; run tools/decompile.sh / apktool-decode.sh", file=sys.stderr)
            continue
        for base, _dirs, files in os.walk(root):
            for fn in files:
                if not fn.endswith(suffixes):
                    continue
                try:
                    blob = open(os.path.join(base, fn), encoding='utf-8', errors='ignore').read()
                except OSError:
                    continue
                for m in SCHEME_RE.finditer(blob):
                    url = m.group(1).rstrip('.,;:')
                    urls[url] += 1
                    try:
                        host = urlsplit(url).hostname
                    except ValueError:
                        continue
                    if host:
                        hosts[host.lower()] += 1
    return urls, hosts


def classify(hosts):
    app, partner, other = [], [], []
    for host, count in sorted(hosts.items(), key=lambda kv: -kv[1]):
        if any(v in host for v in APP):
            app.append((host, count))
        elif any(v in host for v in PARTNER):
            partner.append((host, count))
        elif not any(n in host for n in NOISE) and host != 'www':
            other.append((host, count))
    return app, partner, other


def main():
    ap = argparse.ArgumentParser(description=__doc__.splitlines()[0])
    ap.add_argument('--trees', default='jadx,apktool')
    ap.add_argument('--urls', action='store_true', help='also dump every distinct URL')
    ap.add_argument('--md', action='store_true', help='markdown table output')
    ap.add_argument('--native', metavar='APK',
                    help='scan native libraries inside this APK instead of the source trees')
    args = ap.parse_args()

    if args.native:
        pairs = collect_native(args.native)
        print(f"{len(pairs)} distinct host+path strings in the APK's native libraries\n")
        if args.md:
            print("| Host / path | References |")
            print("|---|---:|")
        for (host, path), count in sorted(pairs.items(), key=lambda kv: (-kv[1], kv[0])):
            print(f"| `{host}{path}` | {count} |" if args.md else f"   {count:>5}  {host}{path}")
        return 0

    urls, hosts = collect([t for t in args.trees.split(',') if t])
    app, partner, other = classify(hosts)

    if args.md:
        print(f"{len(urls)} distinct URLs, {len(hosts)} distinct hosts "
              f"({len(app)} app, {len(partner)} partner/SDK, {len(other)} other)\n")
        for title, rows in (("MovieBox's own", app),
                            ('Platform / SDK / partner', partner),
                            ('Other', other)):
            print(f"### {title}\n")
            print("| Host | References |")
            print("|---|---:|")
            for host, count in rows:
                print(f"| `{host}` | {count} |")
            print()
    else:
        print(f"{len(urls)} distinct URLs, {len(hosts)} distinct hosts\n")
        for title, rows in (("MovieBox's own", app),
                            ('platform / SDK / partner', partner),
                            ('other', other)):
            print(f"== {title} ({len(rows)})")
            for host, count in rows:
                print(f"   {count:>5}  {host}")
            print()
    if args.urls:
        print("== every distinct URL")
        for url, count in sorted(urls.items(), key=lambda kv: (-kv[1], kv[0])):
            print(f"   {count:>5}  {url}")


if __name__ == '__main__':
    raise SystemExit(main())
