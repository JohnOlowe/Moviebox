/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import android.util.Log;
import bv.f;
import com.transsion.transfer.androidasync.AsyncServer;
import com.transsion.transfer.androidasync.AsyncServer$2$a;
import com.transsion.transfer.androidasync.AsyncServer$d;
import com.transsion.transfer.androidasync.util.d;
import com.transsion.transfer.androidasync.x;
import com.transsion.transfer.androidasync.y;
import java.io.Closeable;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.SocketAddress;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.ServerSocketChannel;

class AsyncServer$2
implements Runnable {
    final /* synthetic */ AsyncServer this$0;
    final /* synthetic */ f val$handler;
    final /* synthetic */ AsyncServer$d val$holder;
    final /* synthetic */ InetAddress val$host;
    final /* synthetic */ int val$port;

    AsyncServer$2(AsyncServer asyncServer, InetAddress inetAddress, int n8, f f9, AsyncServer$d d9) {
        this.this$0 = asyncServer;
        this.val$host = inetAddress;
        this.val$port = n8;
        this.val$handler = f9;
        this.val$holder = d9;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void run() {
        y y8;
        int n8;
        Object object;
        Object object2;
        block6: {
            Object object3;
            block8: {
                block7: {
                    object2 = null;
                    try {
                        object = ServerSocketChannel.open();
                    }
                    catch (IOException iOException) {
                        n8 = 0;
                        y8 = null;
                        object2 = iOException;
                        object = null;
                        break block6;
                    }
                    try {
                        y8 = new y((ServerSocketChannel)object);
                    }
                    catch (IOException iOException) {
                        n8 = 0;
                        y8 = null;
                        object2 = iOException;
                        break block6;
                    }
                    try {
                        object2 = this.val$host;
                        if (object2 != null) break block7;
                        int n9 = this.val$port;
                        object2 = new InetSocketAddress(n9);
                        break block8;
                    }
                    catch (IOException iOException) {
                        break block6;
                    }
                }
                object3 = this.val$host;
                int n10 = this.val$port;
                object2 = new InetSocketAddress((InetAddress)object3, n10);
            }
            object3 = ((ServerSocketChannel)object).socket();
            ((ServerSocket)object3).bind((SocketAddress)object2);
            object2 = this.this$0;
            object2 = AsyncServer.e((AsyncServer)object2);
            object2 = ((x)object2).d();
            object2 = y8.i((Selector)object2);
            object3 = this.val$handler;
            ((SelectionKey)object2).attach(object3);
            object3 = this.val$handler;
            AsyncServer$d asyncServer$d = this.val$holder;
            AsyncServer$2$a asyncServer$2$a = new AsyncServer$2$a(this, (ServerSocketChannel)object, y8, (SelectionKey)object2);
            asyncServer$d.a = asyncServer$2$a;
            object3.q(asyncServer$2$a);
            return;
        }
        Log.e("NIO", "wtf", (Throwable)object2);
        int n11 = 2;
        Closeable[] closeableArray = new Closeable[n11];
        boolean bl = false;
        Object var7_13 = null;
        closeableArray[0] = y8;
        n8 = 1;
        closeableArray[n8] = object;
        d.a(closeableArray);
        object = this.val$handler;
        object.g((Exception)object2);
    }
}

