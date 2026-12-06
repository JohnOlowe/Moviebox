#!/usr/bin/env python3
"""
live_client.py -- talk to the real MovieBox mobile API from a workstation.

Why this exists
---------------
The API gates on geography, and the gate reads the X-Forwarded-For header rather than
the socket peer address. That is what lets a machine outside the service region
(including CI or a cloud sandbox) exercise the production endpoints. Nothing is
spoofed beyond that one header, and no user account is involved: the client performs
an anonymous visitor login exactly like the app does.

Requests are signed the same way the app signs them:
  x-tr-signature = <ts>|2|<base64 HMAC-MD5(canonical)>
  x-client-token = <ts>,<md5(reverse(<ts>))>
Both are computed from the same signing key the app falls back to.

Usage
  python3 live_client.py resource 5209002732488643616 --se 1 --ep 1
  python3 live_client.py detail   5209002732488643616
  python3 live_client.py season   5209002732488643616
  python3 live_client.py search   "big little lies"
  python3 live_client.py raw      /wefeed-mobile-bff/subject-api/get?subjectId=...
"""
import base64, hashlib, json, os, sys, time, urllib.parse, urllib.request

HOSTS = ["api6.aoneroom.com", "api4sg.aoneroom.com", "api5.aoneroom.com",
         "api4.aoneroom.com", "api3.aoneroom.com"]
SIGNING_KEY = os.environ.get(
    "MOVIEBOX_SIGNING_KEY", "76iRl07s0xSN9jqmEWAt79EBJZulIQIsV64FZr2O")
# The gate reads this header. Set MOVIEBOX_GEO_IP to any address inside the
# service region; the default is a Nigerian carrier range.
GEO_IP = os.environ.get("MOVIEBOX_GEO_IP", "105.112.0.1")
CLIENT_BUILD = os.environ.get("MOVIEBOX_CLIENT_BUILD", "50020131")



def md5_hex(b):
    return hashlib.md5(b).hexdigest()


def canonical_path(path_and_query):
    q = path_and_query.find("?")
    if q < 0:
        return path_and_query
    pairs = []
    for part in path_and_query[q + 1:].split("&"):
        if not part:
            continue
        eq = part.find("=")
        if eq < 0:
            pairs.append(urllib.parse.unquote(part))
        else:
            pairs.append(urllib.parse.unquote(part[:eq]) + "=" +
                         urllib.parse.unquote(part[eq + 1:]))
    pairs.sort(key=lambda p: p.split("=")[0])
    return path_and_query[:q + 1] + "&".join(pairs)


def signature(method, path_and_query, body, ts, content_type="application/json"):
    body_bytes = body.encode("utf-8") if body is not None else None
    canonical = "\n".join([
        method, "application/json", content_type,
        str(len(body_bytes)) if body_bytes is not None else "",
        str(ts),
        md5_hex(body_bytes) if body_bytes is not None else "",
        canonical_path(path_and_query),
    ])
    key = base64.b64decode(SIGNING_KEY)
    digest = base64.b64encode(
        __import__("hmac").new(key, canonical.encode("utf-8"),
                               hashlib.md5).digest()).decode()
    return "%d|2|%s" % (ts, digest)


def call(host, method, path_and_query, body=None, token=None, timeout=25):
    ts = int(time.time() * 1000)
    headers = {
        "Accept": "application/json",
        "Content-Type": "application/json",
        "x-client-token": "%d,%s" % (ts, md5_hex(str(ts)[::-1].encode())),
        "x-tr-signature": signature(method, path_and_query, body, ts),
        "x-client-info": client_info(device_id()),
        "x-client-build": CLIENT_BUILD,
        "x-forwarded-for": GEO_IP,
        "User-Agent": "okhttp/4.9.3",
    }
    if token:
        headers["Authorization"] = "Bearer " + token
    data = body.encode("utf-8") if body is not None else None
    req = urllib.request.Request("https://" + host + path_and_query,
                                 data=data, headers=headers, method=method)
    try:
        with urllib.request.urlopen(req, timeout=timeout) as r:
            return r.status, r.read().decode("utf-8", "replace")
    except urllib.error.HTTPError as e:
        return e.code, e.read().decode("utf-8", "replace")


_TOKEN = None


def client_info(device_id):
    """The API reads device identity out of this JSON header, not from the body."""
    return json.dumps({
        "package_name": "com.community.oneroom",
        "version_name": "4.0.20.0813.05",
        "version_code": 50020131,
        "os": "android",
        "os_version": "14",
        "device_id": device_id,
        "install_store": "gp",
        "gaid": md5_hex(("hx-mb-gaid:" + device_id).encode()),
        "X-Client-Build": CLIENT_BUILD,
    }, separators=(",", ":"))


_DEVICE = None


def device_id():
    global _DEVICE
    if _DEVICE is None:
        # Mirror the app: a stable md5 of a seed, so repeated runs keep one identity.
        seed = os.environ.get("MOVIEBOX_DEVICE_SEED")
        if seed:
            _DEVICE = md5_hex(("hx-mb-clean-dev-v2:" + seed).encode())
        else:
            _DEVICE = md5_hex(("hx-mb-clean-dev-v2:" + __import__("uuid").uuid4().hex).encode())
    return _DEVICE


def visitor_token(host=None):
    """Anonymous login. Returns a JWT; no account, no credentials."""
    global _TOKEN
    if _TOKEN:
        return _TOKEN
    for h in ([host] if host else []) + HOSTS:
        code, body = call(h, "POST",
                          "/wefeed-mobile-bff/user-api/visitor-login", "{}")
        if code == 200:
            try:
                _TOKEN = json.loads(body)["data"]["token"]
                return _TOKEN
            except Exception:
                pass
    raise SystemExit("visitor-login failed: %s %s" % (code, body[:200]))


def get(path_and_query, host=None):
    """Signed GET with a visitor token, trying each host until one answers 200."""
    token = visitor_token(host)
    last = (0, "")
    for h in ([host] if host else []) + HOSTS:
        code, body = call(h, "GET", path_and_query, token=token)
        if code == 200:
            return h, code, body
        last = (code, body)
        if code == 441:  # token rejected by another host's pool; re-login there
            global _TOKEN
            _TOKEN = None
            token = visitor_token(h)
    return None, last[0], last[1]


def post(path_and_query, payload, host=None):
    token = visitor_token(host)
    last = (0, "")
    for h in ([host] if host else []) + HOSTS:
        code, body = call(h, "POST", path_and_query,
                          json.dumps(payload, separators=(",", ":")), token=token)
        if code == 200:
            return h, code, body
        last = (code, body)
    return None, last[0], last[1]


def resource(sid, se, ep, resolution=None):
    q = "/wefeed-mobile-bff/subject-api/resource?subjectId=%s&se=%d&ep=%d" % (sid, se, ep)
    if resolution:
        q += "&resolution=%d" % resolution
    return get(q)


def season_info(sid):
    return get("/wefeed-mobile-bff/subject-api/season-info?subjectId=%s" % sid)


def detail(sid):
    return get("/wefeed-mobile-bff/subject-api/get?subjectId=%s" % sid)


def search(term):
    return post("/wefeed-mobile-bff/subject-api/search/v2",
                {"keyword": term, "page": 1, "perPage": 20})


def main(argv):
    if len(argv) < 2:
        print(__doc__)
        return 2
    cmd, args = argv[1], argv[2:]
    if cmd == "resource":
        se = int(args[args.index("--se") + 1]) if "--se" in args else 1
        ep = int(args[args.index("--ep") + 1]) if "--ep" in args else 1
        host, code, body = resource(args[0], se, ep)
    elif cmd == "detail":
        host, code, body = detail(args[0])
    elif cmd == "season":
        host, code, body = season_info(args[0])
    elif cmd == "search":
        host, code, body = search(args[0])
    elif cmd == "raw":
        host, code, body = get(args[0])
    else:
        print(__doc__)
        return 2
    print("# host=%s code=%s" % (host, code), file=sys.stderr)
    print(body)
    return 0 if code == 200 else 1


if __name__ == "__main__":
    sys.exit(main(sys.argv))
