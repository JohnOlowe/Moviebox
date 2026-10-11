package com.transsion.transfer.androidasync.future;

/* compiled from: source */
public class n implements b {
    public static final a CANCELLED = new b();
    public static final a COMPLETED = new a();
    boolean cancelled;
    boolean complete;
    private a parent;

    /* compiled from: source */
    class a extends n {
        a() {
            setComplete();
        }
    }

    /* compiled from: source */
    class b extends n {
        b() {
            cancel();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0019, code lost:
        if (r0 == null) goto L_0x001e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x001b, code lost:
        r0.cancel();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x001e, code lost:
        cancelCleanup();
        cleanup();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0024, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean cancel() {
        /*
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.complete     // Catch:{ all -> 0x0008 }
            if (r0 == 0) goto L_0x000a
            monitor-exit(r3)     // Catch:{ all -> 0x0008 }
            r0 = 0
            return r0
        L_0x0008:
            r0 = move-exception
            goto L_0x0025
        L_0x000a:
            boolean r0 = r3.cancelled     // Catch:{ all -> 0x0008 }
            r1 = 1
            if (r0 == 0) goto L_0x0011
            monitor-exit(r3)     // Catch:{ all -> 0x0008 }
            return r1
        L_0x0011:
            r3.cancelled = r1     // Catch:{ all -> 0x0008 }
            com.transsion.transfer.androidasync.future.a r0 = r3.parent     // Catch:{ all -> 0x0008 }
            r2 = 0
            r3.parent = r2     // Catch:{ all -> 0x0008 }
            monitor-exit(r3)     // Catch:{ all -> 0x0008 }
            if (r0 == 0) goto L_0x001e
            r0.cancel()
        L_0x001e:
            r3.cancelCleanup()
            r3.cleanup()
            return r1
        L_0x0025:
            monitor-exit(r3)     // Catch:{ all -> 0x0008 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.transfer.androidasync.future.n.cancel():boolean");
    }

    public boolean isCancelled() {
        boolean z10;
        synchronized (this) {
            try {
                if (!this.cancelled) {
                    a aVar = this.parent;
                    if (aVar == null || !aVar.isCancelled()) {
                        z10 = false;
                    }
                }
                z10 = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    public boolean isDone() {
        return this.complete;
    }

    public a reset() {
        cancel();
        this.complete = false;
        this.cancelled = false;
        return this;
    }

    public boolean setComplete() {
        synchronized (this) {
            try {
                if (this.cancelled) {
                    return false;
                }
                if (this.complete) {
                    return false;
                }
                this.complete = true;
                this.parent = null;
                completeCleanup();
                cleanup();
                return true;
            } catch (Throwable th2) {
                while (true) {
                    throw th2;
                }
            }
        }
    }

    public boolean setParent(a aVar) {
        synchronized (this) {
            try {
                if (isDone()) {
                    return false;
                }
                this.parent = aVar;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* access modifiers changed from: protected */
    public void cancelCleanup() {
    }

    /* access modifiers changed from: protected */
    public void cleanup() {
    }

    /* access modifiers changed from: protected */
    public void completeCleanup() {
    }
}
