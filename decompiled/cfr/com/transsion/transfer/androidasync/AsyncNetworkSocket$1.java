/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import com.transsion.transfer.androidasync.AsyncNetworkSocket;
import com.transsion.transfer.androidasync.ByteBufferList;

class AsyncNetworkSocket$1
implements Runnable {
    final /* synthetic */ AsyncNetworkSocket this$0;
    final /* synthetic */ ByteBufferList val$list;

    AsyncNetworkSocket$1(AsyncNetworkSocket asyncNetworkSocket, ByteBufferList byteBufferList) {
        this.this$0 = asyncNetworkSocket;
        this.val$list = byteBufferList;
    }

    public void run() {
        AsyncNetworkSocket asyncNetworkSocket = this.this$0;
        ByteBufferList byteBufferList = this.val$list;
        asyncNetworkSocket.l(byteBufferList);
    }
}

