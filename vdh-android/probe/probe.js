/* VDH Android compat probe — plain JS, no build step.
   Everything runs locally in an extension page; the only network calls are
   http://127.0.0.1:8787/health (companion detection) and a 1-byte download. */

(function () {
  "use strict";

  var out = document.getElementById("out");
  var lines = [];

  function say(s) {
    lines.push(s);
    out.textContent = lines.join("\n");
  }
  function head(s) {
    say("");
    say("=== " + s + " ===");
  }
  function kv(k, v) {
    say(pad(k) + " : " + v);
  }
  function pad(s) {
    while (s.length < 30) s += " ";
    return s;
  }
  function yes(v) {
    return v ? "YES" : "NO";
  }
  function tOf(obj) {
    if (typeof obj === "undefined" || obj === null) return "ABSENT";
    return "present (" + typeof obj + ")";
  }
  function sleep(ms) {
    return new Promise(function (r) { setTimeout(r, ms); });
  }
  function timeoutSignal(ms) {
    if (typeof AbortSignal !== "undefined" && AbortSignal.timeout) return AbortSignal.timeout(ms);
    var c = new AbortController();
    setTimeout(function () { c.abort(); }, ms);
    return c.signal;
  }

  var C = (typeof chrome !== "undefined") ? chrome : (typeof browser !== "undefined" ? browser : null);

  /* ---------------------------------------------------------------- header */
  function header() {
    var m = C && C.runtime && C.runtime.getManifest ? C.runtime.getManifest() : { version: "?" };
    say("VDH Android Compat Probe 1.0.0  —  " + new Date().toISOString());
    kv("probe version", m.version);
    kv("extension id", C && C.runtime && C.runtime.id ? C.runtime.id : "?");
    kv("manifest_version", m.manifest_version);
    kv("navigator.userAgent", navigator.userAgent);
    kv("platform", navigator.platform || "?");
    kv("hardwareConcurrency", navigator.hardwareConcurrency || "?");
    kv("deviceMemory (GB)", navigator.deviceMemory || "?");
    kv("screen", screen.width + "x" + screen.height + " @" + (window.devicePixelRatio || 1));
    if (C && C.runtime && C.runtime.getPlatformInfo) {
      C.runtime.getPlatformInfo(function (info) {
        kv("getPlatformInfo.os", info ? info.os + "/" + info.arch : "null");
      });
    } else {
      kv("getPlatformInfo.os", "API MISSING");
    }
  }

  /* ------------------------------------------------------------ API surface */
  function apis() {
    head("EXTENSION API SURFACE (what VDH Pro needs)");
    var c = C || {};
    kv("runtime.sendMessage", tOf(c.runtime && c.runtime.sendMessage));
    kv("runtime.connectNative", tOf(c.runtime && c.runtime.connectNative));
    kv("runtime.sendNativeMessage", tOf(c.runtime && c.runtime.sendNativeMessage));
    kv("tabs", tOf(c.tabs));
    kv("tabs.create", tOf(c.tabs && c.tabs.create));
    kv("tabs.sendMessage", tOf(c.tabs && c.tabs.sendMessage));
    kv("webRequest", tOf(c.webRequest));
    kv("webRequest.onSendHeaders", tOf(c.webRequest && c.webRequest.onSendHeaders));
    kv("webRequest.onResponseStarted", tOf(c.webRequest && c.webRequest.onResponseStarted));
    kv("webNavigation", tOf(c.webNavigation));
    kv("scripting.executeScript", tOf(c.scripting && c.scripting.executeScript));
    kv("declarativeNetRequest", tOf(c.declarativeNetRequest));
    kv("  DNR.updateSessionRules", tOf(c.declarativeNetRequest && c.declarativeNetRequest.updateSessionRules));
    kv("downloads", tOf(c.downloads));
    kv("  downloads.download", tOf(c.downloads && c.downloads.download));
    kv("  downloads.search", tOf(c.downloads && c.downloads.search));
    kv("  downloads.onDeterminingFilename", tOf(c.downloads && c.downloads.onDeterminingFilename));
    kv("notifications", tOf(c.notifications && c.notifications.create));
    kv("contextMenus.update", tOf(c.contextMenus && c.contextMenus.update));
    kv("action", tOf(c.action));
    kv("  action.openPopup", tOf(c.action && c.action.openPopup));
    kv("  action.setBadgeTextColor", tOf(c.action && c.action.setBadgeTextColor));
    kv("sidePanel", tOf(c.sidePanel));
    kv("offscreen", tOf(c.offscreen));
  }

  /* ----------------------------------------------------- service worker boot */
  async function serviceWorker() {
    head("MV3 SERVICE WORKER (hard requirement for VDH Pro)");
    var stored = await new Promise(function (res) {
      try {
        C.storage.local.get(["swBoot", "swVersion"], function (v) { res(v || {}); });
      } catch (e) { res({}); }
    });
    var booted = false;
    if (stored.swBoot) {
      kv("sw.js executed", "YES (at " + new Date(stored.swBoot).toISOString() + ")");
      kv("sw.js → page latency", (Date.now() - stored.swBoot) + " ms");
    } else {
      kv("sw.js executed", "NO — MV3 module service worker did not run");
    }
    if (stored.swBoot) booted = true;
    var t0 = Date.now();
    try {
      var reply = await new Promise(function (res, rej) {
        try {
          C.runtime.sendMessage({ type: "ping" }, function (r) {
            if (C.runtime.lastError) rej(new Error(C.runtime.lastError.message));
            else if (!r) rej(new Error("empty response"));
            else res(r);
          });
        } catch (e) { rej(e); }
      });
      kv("message → SW → reply", "OK in " + (Date.now() - t0) + " ms");
      kv("SW bootedAt", new Date(reply.bootedAt).toISOString());
      return true;
    } catch (e) {
      kv("message → SW → reply", "FAILED: " + (e && e.message ? e.message : e));
      return false;
    }
  }

  /* --------------------------------------------------------------- storage */
  async function opfs() {
    head("OPFS + QUOTA (VDH writes finished media here before download)");
    kv("navigator.storage", typeof navigator.storage);
    kv("navigator.storage.getDirectory", tOf(navigator.storage && navigator.storage.getDirectory));
    try {
      var est = await navigator.storage.estimate();
      kv("quota", (est.quota / 1048576).toFixed(0) + " MB");
      kv("usage", (est.usage / 1048576).toFixed(1) + " MB");
    } catch (e) {
      kv("storage.estimate", "FAILED: " + e);
    }
    try {
      var root = await navigator.storage.getDirectory();
      var fh = await root.getFileHandle("vdh-probe.bin", { create: true });
      var w = await fh.createWritable();
      var chunk = new Uint8Array(1048576);
      var t0 = Date.now();
      for (var i = 0; i < 16; i++) await w.write(chunk);
      await w.close();
      var dt = Date.now() - t0;
      var f = await fh.getFile();
      kv("write 16 MB", "OK in " + dt + " ms (" + (dt ? (16000 / dt).toFixed(1) : "inf") + " MB/s)");
      kv("file size on disk", f.size + " bytes");
      await root.removeEntry("vdh-probe.bin");
      kv("delete", "OK");
    } catch (e) {
      kv("OPFS write", "FAILED: " + (e && e.message ? e.message : e));
    }
  }

  /* ----------------------------------------------------------------- WASM */
  async function wasm() {
    head("WASM (VDH muxes with ffmpeg.wasm / libav-6.5.7.1)");
    kv("WebAssembly", typeof WebAssembly);
    kv("SharedArrayBuffer", typeof SharedArrayBuffer);
    kv("crossOriginIsolated", String(!!self.crossOriginIsolated));
    kv("worker threads usable", yes(typeof SharedArrayBuffer !== "undefined" && !!self.crossOriginIsolated));
    try {
      await WebAssembly.instantiate(new Uint8Array([0, 97, 115, 109, 1, 0, 0, 0]), {});
      kv("instantiate minimal module", "OK");
    } catch (e) {
      kv("instantiate minimal module", "FAILED: " + e);
    }
    var sizes = [256, 512, 1024];
    for (var i = 0; i < sizes.length; i++) {
      var mb = sizes[i];
      var m = null;
      try {
        m = new WebAssembly.Memory({ initial: mb * 16, maximum: 65536 });
        new Uint8Array(m.buffer)[m.buffer.byteLength - 1] = 1;
        kv("memory " + mb + " MB", "allocated");
      } catch (e) {
        kv("memory " + mb + " MB", "FAILED: " + (e && e.message ? e.message : e));
      }
      m = null;
    }
    say("(>= 2 GB WASM heap is not probed: it can kill the tab on Android.)");
  }

  /* --------------------------------------------------------- module worker */
  async function worker() {
    head("MODULE WORKER (VDH's muxer runs in a worker)");
    if (typeof Worker === "undefined") {
      kv("Worker", "MISSING");
      return;
    }
    try {
      var url = C.runtime.getURL("worker-test.js");
      var w = new Worker(url, { type: "module" });
      var res = await new Promise(function (resolve) {
        var done = false;
        w.onmessage = function (ev) { done = true; resolve(ev.data); };
        w.onerror = function (ev) { if (!done) resolve({ ok: false, err: ev.message || "worker error" }); };
        setTimeout(function () { if (!done) resolve({ ok: false, err: "timeout" }); }, 5000);
        w.postMessage("hello");
      });
      kv("new Worker(type=module)", res.ok ? "OK" : "FAILED: " + res.err);
      kv("  wasm inside worker", yes(res.wasm));
      kv("  SAB inside worker", yes(res.sab));
      kv("  OPFS inside worker", yes(res.opfs));
      w.terminate();
    } catch (e) {
      kv("new Worker(type=module)", "FAILED: " + (e && e.message ? e.message : e));
    }
  }

  /* ------------------------------------------------------------- WebCrypto */
  async function cryptoTest() {
    head("WEBCRYPTO AES-CBC (needed to decrypt AES-128 HLS segments)");
    try {
      var keyBytes = new Uint8Array(16);
      var key = await crypto.subtle.importKey("raw", keyBytes, { name: "AES-CBC" }, false, ["encrypt", "decrypt"]);
      var iv = new Uint8Array(16);
      var ct = await crypto.subtle.encrypt({ name: "AES-CBC", iv: iv }, key, new Uint8Array(32));
      var pt = await crypto.subtle.decrypt({ name: "AES-CBC", iv: iv }, key, ct);
      kv("AES-CBC encrypt+decrypt", pt.byteLength === 32 ? "OK (32-byte round trip)" : "unexpected length " + pt.byteLength);
    } catch (e) {
      kv("AES-CBC encrypt+decrypt", "FAILED: " + (e && e.message ? e.message : e));
    }
  }

  /* ------------------------------------------------------------- downloads */
  async function downloads() {
    head("chrome.downloads (VDH's final save step)");
    if (!(C.downloads && C.downloads.download)) {
      kv("downloads.download", "MISSING — VDH cannot save without the companion app");
      return;
    }
    var blobUrl;
    try {
      blobUrl = URL.createObjectURL(new Blob(["vdh probe " + Date.now()], { type: "text/plain" }));
      var id = await new Promise(function (res, rej) {
        try {
          C.downloads.download({ url: blobUrl, filename: "vdh-probe/dir-test.txt", conflictAction: "uniquify", saveAs: false },
            function (d) {
              if (C.runtime.lastError) rej(new Error(C.runtime.lastError.message));
              else res(d);
            });
        } catch (e) { rej(e); }
      });
      kv("downloads.download", "accepted, id=" + id);
      await sleep(1500);
      var items = await new Promise(function (res) {
        try { C.downloads.search({ limit: 5, orderBy: ["-startTime"] }, function (r) { res(r || []); }); }
        catch (e) { res([]); }
      });
      var hit = items.filter(function (it) { return it && it.url === blobUrl; })[0] || items[0];
      if (hit) {
        kv("  state", hit.state + (hit.error ? " (" + hit.error + ")" : ""));
        kv("  reported filename", hit.filename || "(empty)");
        kv("  bytes", (hit.bytesReceived || 0) + " / " + (hit.totalBytes || 0));
        kv("  subdir preserved", /[\\/]vdh-probe[\\/]/.test(hit.filename || "") ? "YES" : "NO");
        kv("  basename preserved", /dir-test/.test(hit.filename || "") ? "YES" : "NO");
      } else {
        kv("  search result", "no entry visible (downloads.search may be unimplemented)");
      }
    } catch (e) {
      kv("downloads.download", "FAILED: " + (e && e.message ? e.message : e));
    } finally {
      if (blobUrl) URL.revokeObjectURL(blobUrl);
    }
  }

  /* -------------------------------------------------------- companion probe */
  async function companion() {
    head("NATIVE COMPANION (our vdh-companion app on 127.0.0.1:8787)");
    var ports = [8787];
    for (var i = 0; i < ports.length; i++) {
      var p = ports[i];
      var t0 = Date.now();
      try {
        var r = await fetch("http://127.0.0.1:" + p + "/health", {
          method: "GET", cache: "no-store", signal: timeoutSignal(1500)
        });
        var body = await r.text();
        kv("127.0.0.1:" + p, "REACHABLE, HTTP " + r.status + " in " + (Date.now() - t0) + " ms");
        kv("  body", body.slice(0, 120));
      } catch (e) {
        var msg = (e && e.message) ? e.message : String(e);
        kv("127.0.0.1:" + p, "not reachable (" + (Date.now() - t0) + " ms): " + msg);
      }
    }
    say("(refused/timeout is the expected result until the companion is installed;");
    say(" a CORS or 'blocked by policy' error instead means loopback is firewalled.)");
  }

  /* -------------------------------------------------------------- verdict */
  function verdict(swOk) {
    head("VERDICT");
    var c = C || {};
    var need = {
      "MV3 service worker": swOk,
      "webRequest.onSendHeaders": !!(c.webRequest && c.webRequest.onSendHeaders),
      "tabs.create": !!(c.tabs && c.tabs.create),
      "storage.local": !!(c.storage && c.storage.local),
      "OPFS getDirectory": !!(navigator.storage && navigator.storage.getDirectory),
      "WebAssembly": typeof WebAssembly !== "undefined",
      "Worker(module)": typeof Worker !== "undefined"
    };
    var hardFail = 0;
    Object.keys(need).forEach(function (k) {
      if (!need[k]) hardFail++;
      kv(k, need[k] ? "ok" : "MISSING");
    });
    say("");
    if (hardFail === 0) {
      say("Extension-side VDH Pro can run here. Remaining question is the");
      say("download/save path (downloads.onDeterminingFilename + companion).");
    } else {
      say("This browser cannot host VDH Pro as-is (" + hardFail + " hard requirement(s) missing).");
      say("Use a build that implements MV3 service workers, or the MV2 variant.");
    }
  }

  /* ------------------------------------------------------------------ main */
  async function run() {
    lines = [];
    out.textContent = "";
    var swOk = false;
    try { header(); } catch (e) { say("header failed: " + e); }
    try { apis(); } catch (e) { say("api probe failed: " + e); }
    try { swOk = await serviceWorker(); } catch (e) { say("sw probe failed: " + e); }
    try { await opfs(); } catch (e) { say("opfs probe failed: " + e); }
    try { await wasm(); } catch (e) { say("wasm probe failed: " + e); }
    try { await worker(); } catch (e) { say("worker probe failed: " + e); }
    try { await cryptoTest(); } catch (e) { say("crypto probe failed: " + e); }
    try { await downloads(); } catch (e) { say("downloads probe failed: " + e); }
    try { await companion(); } catch (e) { say("companion probe failed: " + e); }
    try { verdict(swOk); } catch (e) { say("verdict failed: " + e); }
    say("");
    say("— end of report —");
  }

  document.getElementById("copy").addEventListener("click", async function () {
    var text = out.textContent;
    try {
      await navigator.clipboard.writeText(text);
      document.getElementById("copy").textContent = "Copied ✓";
    } catch (e) {
      var r = document.createRange();
      r.selectNodeContents(out);
      var sel = window.getSelection();
      sel.removeAllRanges();
      sel.addRange(r);
      document.getElementById("copy").textContent = "Selected — copy manually";
    }
    setTimeout(function () { document.getElementById("copy").textContent = "Copy report"; }, 2500);
  });

  document.getElementById("rerun").addEventListener("click", function () { run(); });

  run();
})();
