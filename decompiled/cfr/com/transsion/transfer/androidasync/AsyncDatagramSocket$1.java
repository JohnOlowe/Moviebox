/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import com.transsion.transfer.androidasync.AsyncDatagramSocket;
import java.nio.ByteBuffer;

class AsyncDatagramSocket$1
implements Runnable {
    final /* synthetic */ AsyncDatagramSocket this$0;
    final /* synthetic */ ByteBuffer val$buffer;
    final /* synthetic */ String val$host;
    final /* synthetic */ int val$port;

    AsyncDatagramSocket$1(AsyncDatagramSocket asyncDatagramSocket, String string2, int n8, ByteBuffer byteBuffer) {
        this.this$0 = asyncDatagramSocket;
        this.val$host = string2;
        this.val$port = n8;
        this.val$buffer = byteBuffer;
    }

    public void run() {
        AsyncDatagramSocket asyncDatagramSocket = this.this$0;
        String string2 = this.val$host;
        int n8 = this.val$port;
        ByteBuffer byteBuffer = this.val$buffer;
        asyncDatagramSocket.F(string2, n8, byteBuffer);
    }
}

