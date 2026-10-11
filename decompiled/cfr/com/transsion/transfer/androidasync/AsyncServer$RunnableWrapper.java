/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import android.os.Handler;
import com.transsion.transfer.androidasync.ThreadQueue;

class AsyncServer$RunnableWrapper
implements Runnable {
    Handler handler;
    boolean hasRun;
    Runnable runnable;
    ThreadQueue threadQueue;

    private AsyncServer$RunnableWrapper() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public void run() {
        // MONITORENTER : this
        boolean bl = this.hasRun;
        if (bl) {
            // MONITOREXIT : this
            return;
        }
        this.hasRun = bl = true;
        // MONITOREXIT : this
        bl = false;
        Object var2_3 = null;
        try {
            Runnable runnable2 = this.runnable;
            runnable2.run();
            return;
        }
        finally {
            this.threadQueue.remove(this);
            this.handler.removeCallbacks(this);
            this.threadQueue = null;
            this.handler = null;
            this.runnable = null;
        }
    }
}

