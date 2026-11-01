// MV3 module service worker. If this file ever executes, the browser supports
// MV3 service-worker extensions (the single most important compatibility gate
// for Video DownloadHelper Pro). It records the boot time and answers pings.

const bootedAt = Date.now();

chrome.storage.local.set({ swBoot: bootedAt, swVersion: "1.0.0" });

chrome.runtime.onMessage.addListener((msg, _sender, sendResponse) => {
  if (msg && msg.type === "ping") {
    sendResponse({ ok: true, bootedAt, now: Date.now() });
    return true;
  }
  return false;
});

// Proves the worker was started via the event that matters in practice:
// the toolbar action click (VDH relies on action.onClicked in "window" mode).
chrome.action.onClicked.addListener(() => {
  chrome.storage.local.set({ swLastActionClick: Date.now() });
});
