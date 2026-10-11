/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import com.transsion.transfer.androidasync.AsyncNetworkSocket;

class AsyncNetworkSocket$3
implements Runnable {
    final /* synthetic */ AsyncNetworkSocket this$0;

    AsyncNetworkSocket$3(AsyncNetworkSocket asyncNetworkSocket) {
        this.this$0 = asyncNetworkSocket;
    }

    public void run() {
        this.this$0.resume();
    }
}

