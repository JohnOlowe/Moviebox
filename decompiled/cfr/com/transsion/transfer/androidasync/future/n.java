/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.future;

import com.transsion.transfer.androidasync.future.a;
import com.transsion.transfer.androidasync.future.b;
import com.transsion.transfer.androidasync.future.n$a;
import com.transsion.transfer.androidasync.future.n$b;

public class n
implements b {
    public static final a CANCELLED;
    public static final a COMPLETED;
    boolean cancelled;
    boolean complete;
    private a parent;

    static {
        n n8 = new n$a();
        COMPLETED = n8;
        n8 = new n$b();
        CANCELLED = n8;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public boolean cancel() {
        // MONITORENTER : this
        boolean bl2 = this.complete;
        if (bl2) {
            // MONITOREXIT : this
            return false;
        }
        bl2 = this.cancelled;
        boolean bl = true;
        if (bl2) {
            // MONITOREXIT : this
            return bl;
        }
        this.cancelled = bl;
        a a9 = this.parent;
        this.parent = null;
        // MONITOREXIT : this
        if (a9 != null) {
            a9.cancel();
        }
        this.cancelCleanup();
        this.cleanup();
        return bl;
    }

    protected void cancelCleanup() {
    }

    protected void cleanup() {
    }

    protected void completeCleanup() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean isCancelled() {
        synchronized (this) {
            try {
                boolean bl = this.cancelled;
                if (bl) return true;
                a a9 = this.parent;
                if (a9 == null) return false;
                bl = a9.isCancelled();
                if (!bl) return false;
                return true;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    public boolean isDone() {
        return this.complete;
    }

    public a reset() {
        this.cancel();
        this.complete = false;
        this.cancelled = false;
        return this;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean setComplete() {
        synchronized (this) {
            try {
                boolean bl = this.cancelled;
                if (bl) {
                    return false;
                }
                bl = this.complete;
                if (bl) {
                    return false;
                }
                this.complete = bl = true;
                this.parent = null;
                // MONITOREXIT @DISABLED, blocks:[0, 2] lbl13 : MonitorExitStatement: MONITOREXIT : this
                this.completeCleanup();
                this.cleanup();
                return bl;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean setParent(a a9) {
        synchronized (this) {
            Throwable throwable2;
            block4: {
                try {
                    boolean bl = this.isDone();
                    if (bl) {
                        return false;
                    }
                }
                catch (Throwable throwable2) {
                    break block4;
                }
                this.parent = a9;
                return true;
            }
            throw throwable2;
        }
    }
}

