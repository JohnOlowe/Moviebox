// Module worker used to test: worker creation, module type, WASM instantiation,
// SharedArrayBuffer visibility inside a worker, and OPFS access in a worker.

self.onmessage = async (ev) => {
  const out = { type: "worker", ok: true, wasm: false, sab: false, opfs: false, msg: String(ev.data || "") };
  try {
    out.sab = typeof SharedArrayBuffer !== "undefined";
    out.crossOriginIsolated = !!self.crossOriginIsolated;
    // Minimal valid WASM module: (module)
    const bytes = new Uint8Array([0x00, 0x61, 0x73, 0x6d, 0x01, 0x00, 0x00, 0x00]);
    await WebAssembly.instantiate(bytes, {});
    out.wasm = true;
    if (navigator.storage && navigator.storage.getDirectory) {
      const root = await navigator.storage.getDirectory();
      const fh = await root.getFileHandle("vdh-probe-worker.tmp", { create: true });
      const w = await fh.createWritable();
      await w.write(new Uint8Array(1024));
      await w.close();
      out.opfs = true;
      await root.removeEntry("vdh-probe-worker.tmp");
    }
  } catch (e) {
    out.ok = false;
    out.err = String(e);
  }
  self.postMessage(out);
};
