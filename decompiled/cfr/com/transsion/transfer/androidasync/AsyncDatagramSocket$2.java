/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import com.transsion.transfer.androidasync.AsyncDatagramSocket;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;

class AsyncDatagramSocket$2
implements Runnable {
    final /* synthetic */ AsyncDatagramSocket this$0;
    final /* synthetic */ InetSocketAddress val$address;
    final /* synthetic */ ByteBuffer val$buffer;

    AsyncDatagramSocket$2(AsyncDatagramSocket asyncDatagramSocket, InetSocketAddress inetSocketAddress, ByteBuffer byteBuffer) {
        this.this$0 = asyncDatagramSocket;
        this.val$address = inetSocketAddress;
        this.val$buffer = byteBuffer;
    }

    public void run() {
        AsyncDatagramSocket asyncDatagramSocket = this.this$0;
        InetSocketAddress inetSocketAddress = this.val$address;
        ByteBuffer byteBuffer = this.val$buffer;
        asyncDatagramSocket.H(inetSocketAddress, byteBuffer);
    }
}

