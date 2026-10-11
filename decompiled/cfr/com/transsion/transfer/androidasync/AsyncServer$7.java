/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import android.util.Log;
import com.transsion.transfer.androidasync.AsyncDatagramSocket;
import com.transsion.transfer.androidasync.AsyncServer;
import com.transsion.transfer.androidasync.util.d;
import java.io.Closeable;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.channels.DatagramChannel;

class AsyncServer$7
implements Runnable {
    final /* synthetic */ AsyncServer this$0;
    final /* synthetic */ AsyncDatagramSocket val$handler;
    final /* synthetic */ String val$host;
    final /* synthetic */ int val$port;
    final /* synthetic */ DatagramChannel val$socket;

    AsyncServer$7(AsyncServer asyncServer, String string2, int n8, AsyncDatagramSocket asyncDatagramSocket, DatagramChannel datagramChannel) {
        this.this$0 = asyncServer;
        this.val$host = string2;
        this.val$port = n8;
        this.val$handler = asyncDatagramSocket;
        this.val$socket = datagramChannel;
    }

    public void run() {
        Object object = this.val$host;
        int n8 = this.val$port;
        InetSocketAddress inetSocketAddress = new InetSocketAddress((String)object, n8);
        object = this.this$0;
        AsyncDatagramSocket asyncDatagramSocket = this.val$handler;
        AsyncServer.f((AsyncServer)object, asyncDatagramSocket);
        object = this.val$socket;
        try {
            ((DatagramChannel)object).connect(inetSocketAddress);
        }
        catch (IOException iOException) {
            Log.e("NIO", "Datagram error", iOException);
            DatagramChannel datagramChannel = this.val$socket;
            int n9 = 1;
            object = new Closeable[n9];
            n8 = 0;
            asyncDatagramSocket = null;
            object[0] = datagramChannel;
            d.a((Closeable[])object);
        }
    }
}

