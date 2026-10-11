/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import com.transsion.transfer.androidasync.AsyncServer;
import java.util.concurrent.Semaphore;

public final class d
implements Runnable {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ Semaphore b;

    public /* synthetic */ d(Runnable runnable2, Semaphore semaphore) {
        this.a = runnable2;
        this.b = semaphore;
    }

    public final void run() {
        Runnable runnable2 = this.a;
        Semaphore semaphore = this.b;
        AsyncServer.a(runnable2, semaphore);
    }
}

