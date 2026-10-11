/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import com.transsion.transfer.androidasync.AsyncServer;
import com.transsion.transfer.androidasync.future.a;
import java.util.PriorityQueue;

class AsyncServer$Scheduled
implements a,
Runnable {
    boolean cancelled;
    public Runnable runnable;
    public AsyncServer server;
    public long time;

    public AsyncServer$Scheduled(AsyncServer asyncServer, Runnable runnable2, long l8) {
        this.server = asyncServer;
        this.runnable = runnable2;
        this.time = l8;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean cancel() {
        AsyncServer asyncServer = this.server;
        synchronized (asyncServer) {
            boolean bl;
            Object object = this.server;
            object = ((AsyncServer)object).e;
            this.cancelled = bl = ((PriorityQueue)object).remove(this);
            return bl;
        }
    }

    public boolean isCancelled() {
        return this.cancelled;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean isDone() {
        AsyncServer asyncServer = this.server;
        synchronized (asyncServer) {
            try {
                boolean bl = this.cancelled;
                if (bl) return false;
                Object object = this.server;
                object = ((AsyncServer)object).e;
                bl = ((PriorityQueue)object).contains(this);
                if (bl) return false;
                return true;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    public void run() {
        this.runnable.run();
    }
}

