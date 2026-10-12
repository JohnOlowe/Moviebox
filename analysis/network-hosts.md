# What the app talks to — and what DNS filtering can do about it

Two questions live here: which hosts MovieBox actually reaches, and whether blocking
them at the resolver is a useful lever. The short version: DNS filtering is the right
tool for ad networks and telemetry, and this app has **no third-party ad network** to
block. The dialogs and the paywall ride the app's own backend.

Both tables below are generated, not hand-written:

```bash
python3 tools/scan-hosts.py --md                        # hosts named in the sources
python3 tools/scan-hosts.py --native MovieBox_signed2.apk --md   # hosts inside the .so files
```

Neither is exhaustive — a host assembled at runtime, or from fragments inside a
compiled library, does not appear. To see the real list you have to watch DNS (last
section).

## Hosts named in the app's own code

62 distinct URLs, 45 distinct hosts (9 app, 25 partner/SDK, 8 other)

### MovieBox's own

| Host | References |
|---|---:|
| `h5-static.aoneroom.com` | 13 |
| `i-api.aoneroom.com` | 6 |
| `test-acdn.aoneroom.com` | 6 |
| `i-api-test.aoneroom.com` | 4 |
| `h5.aoneroom.com` | 4 |
| `h5-aoneroom.com` | 2 |
| `moviebox.ng` | 2 |
| `v.aoneroom.com` | 2 |
| `m.mvbrowse.com` | 2 |

### Platform / SDK / partner

| Host | References |
|---|---:|
| `cdn2.palmplaystore.com` | 20 |
| `api.twibida.com` | 9 |
| `feature-api.palmplaystore.com` | 6 |
| `test-feature-api.palmplaystore.com` | 6 |
| `devtest-api.twibida.com` | 5 |
| `test-api.twibida.com` | 5 |
| `api.ahagamecenter.com` | 4 |
| `cbiexpress.com` | 4 |
| `mi-pre.shalltry.com` | 4 |
| `tracking.twibida.com` | 4 |
| `test-tracking.twibida.com` | 4 |
| `tapi.ahagamecenter.com` | 2 |
| `test-empower-api.palmplaystore.com` | 2 |
| `ind-empower-api.palmplaystore.com` | 2 |
| `empower-api.palmplaystore.com` | 2 |
| `test-gslb.shalltry.com` | 2 |
| `gslb.shalltry.com` | 2 |
| `api.paynicorn.com` | 2 |
| `cashier-serverweb.paynicorn.com` | 2 |
| `cdn.shalltry.com` | 2 |
| `test-open-api.hakunaymatata.com` | 2 |
| `open-api.hakunaymatata.com` | 2 |
| `test-upgrade-api.palmplaystore.com` | 2 |
| `app-manage-api.shalltry.com` | 2 |
| `test-cdn.palmplaystore.com` | 2 |

### Other

| Host | References |
|---|---:|
| `www.baidu.com` | 8 |
| `play.google.com` | 4 |
| `raw.githubusercontent.com` | 2 |
| `time1.google.com` | 2 |
| `time.cloudflare.com` | 2 |
| `www.pool.ntp.org` | 2 |
| `maps.googleapis.com` | 2 |
| `api.opensubtitles.com` | 2 |


## Endpoints inside the native libraries

Compiled code, so these never show up in the Java or smali. Filtering noise
(LLVM/Chromium build strings, XML namespaces, AndroidX class paths), what's left is
an Alibaba Cloud media stack:

| Endpoint | What it looks like |
|---|---|
| `cloud-config-service.rtc.aliyuncs.com/configservice/v1/getPlayerConfig` | player configuration fetched at start-up |
| `vpp-license-proxy.aliyuncs.com/getAppCert`, `…/reportVerifyInfo` | DRM/licence proxy |
| `vod-license-proxy-pre.aliyun-inc.com/…` | the same, pre-release |
| `videocloud.cn-hangzhou.log.aliyuncs.com/logstores/newplayer/track` | player telemetry |
| `px.ucweb.com/upload` | Alibaba/UC telemetry |
| `ntp.aliyun.com`, `dns.alidns.com/resolve` | time sync, and **DNS over HTTPS** |

`libGETMODPC.so` is in this set — it is the native bridge, and it names no endpoint of
its own; the bridge talks to whatever Java hands it.

## What this means for DNS filtering

**There is no ad network here.** No `com.google.android.gms.ads`, no AppLovin, Unity,
ByteDance/Pangle, Mintegral, Vungle, ironSource, Tapjoy, InMobi, AdColony or Meta ads
in 62,068 classes. So a blocklist has nothing of the usual kind to catch. What the
blocklists are for — ad domains — barely exists in this app.

**The nags and the paywall are not separable.** `i-api.aoneroom.com` serves the video
lists, the configs, the upsell and the entitlement answer over one host and one TLS
connection. `feature-api` / `empower-api` / `upgrade-api` on `palmplaystore.com` are
the platform's config and entitlement services. Blocking any of them does not remove a
dialog — it removes the API. The app does not get quieter, it gets broken.

**Telemetry, on the other hand, is blockable**, and nothing user-visible depends on it:

* `videocloud.*.log.aliyuncs.com` (player telemetry)
* `px.ucweb.com` (Alibaba/UC telemetry)
* `tracking.twibida.com` (tracking endpoint)

**And a caveat that undermines the whole approach for the media path:** the native
libraries contain `dns.alidns.com/resolve` — DNS over HTTPS. A lookup made that way
never touches your configured resolver, so a private-DNS blocklist cannot see it or
stop it. Any SDK doing DoH does the same. This is the single biggest reason DNS
filtering is a partial tool rather than a lever here.

**Finally, DNS cannot change an entitlement.** "Premium" is answered by a server. A
filtered query either reaches that server or does not; nothing at the resolver makes
the answer yes. Blocking the endpoint does not unlock anything — it fails the check,
which is the opposite of unlocking.

## Setting it up anyway (it is worth it for telemetry and for other apps)

**Android 9+, no root, two minutes.** Settings → Network & internet → Private DNS →
*Private DNS provider hostname*:

| Provider | Hostname | Notes |
|---|---|---|
| AdGuard DNS | `dns.adguard-dns.com` | ads + trackers; family variant `dns-family.adguard-dns.com` adds adult sites |
| NextDNS | `<your-id>.dns.nextdns.io` | create a profile at nextdns.io first — this is the one to use, see below |
| Mullvad | `adblock.dns.mullvad.net` | ads + trackers |
| Control D | `p2.freedns.controld.com` | free blocking tier |

**NextDNS is the useful one here**, for two reasons: it has a query log, and it lets
you block or allow individual names. Free tier is 300,000 queries/month. In the
profile, pick blocklists (HaGeZi *multi normal*, OISD, AdGuard DNS filter), then add
the telemetry hosts above to a deny list if the blocklists miss them.

**Older Android, or you want per-app rules:** AdGuard for Android (from adguard.com —
Google Play will not host it) or the NextDNS app. Both run as a local VPN: no root, and
they see every query the device makes.

**Whole network:** AdGuard Home or Pi-hole on a spare machine or router, with the
router handing out that address as DNS.

## The only way to know what the dialogs actually use

Guessing from strings has limits; watching has none. Point the device at a NextDNS
profile, open the app, trigger the popup you care about, then read the **Logs** tab —
every name resolved in that window, timestamped. That tells you, factually, which host
serves it. If it turns out to be a third-party domain, it is a blocklist entry. If it
is the app's own API host, then the honest answer is the one above: same host as the
video list, so it cannot be filtered without breaking the app.

For a second opinion on the same question, the query log from a Pi-hole on the network
shows the same thing for every device at once.
