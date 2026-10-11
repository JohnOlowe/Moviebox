/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import com.transsion.transfer.androidasync.AsyncNetworkSocket;

class AsyncNetworkSocket$2
implements Runnable {
    final /* synthetic */ AsyncNetworkSocket this$0;

    AsyncNetworkSocket$2(AsyncNetworkSocket asyncNetworkSocket) {
        this.this$0 = asyncNetworkSocket;
    }

    public void run() {
        this.this$0.pause();
    }
}

