/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import com.transsion.transfer.androidasync.AsyncServer;
import com.transsion.transfer.androidasync.x;
import java.util.concurrent.Semaphore;

class AsyncServer$1
implements Runnable {
    final /* synthetic */ AsyncServer this$0;
    final /* synthetic */ x val$currentSelector;
    final /* synthetic */ Semaphore val$semaphore;

    AsyncServer$1(AsyncServer asyncServer, x x8, Semaphore semaphore) {
        this.this$0 = asyncServer;
        this.val$currentSelector = x8;
        this.val$semaphore = semaphore;
    }

    public void run() {
        AsyncServer.j(this.val$currentSelector);
        this.val$semaphore.release();
    }
}

