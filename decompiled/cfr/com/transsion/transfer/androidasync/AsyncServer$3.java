/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import bv.b;
import bv.h;
import com.transsion.transfer.androidasync.AsyncServer;
import com.transsion.transfer.androidasync.AsyncServer$b;
import com.transsion.transfer.androidasync.future.n;
import com.transsion.transfer.androidasync.util.d;
import com.transsion.transfer.androidasync.x;
import java.io.Closeable;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;

class AsyncServer$3
implements Runnable {
    final /* synthetic */ AsyncServer this$0;
    final /* synthetic */ InetSocketAddress val$address;
    final /* synthetic */ b val$callback;
    final /* synthetic */ AsyncServer$b val$cancel;
    final /* synthetic */ h val$createCallback;

    AsyncServer$3(AsyncServer asyncServer, AsyncServer$b b9, b b10, h h9, InetSocketAddress inetSocketAddress) {
        this.this$0 = asyncServer;
        this.val$cancel = b9;
        this.val$callback = b10;
        this.val$address = inetSocketAddress;
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void run() {
        void var2_5;
        SocketChannel socketChannel;
        int n8;
        Object object;
        AsyncServer$b asyncServer$b;
        block6: {
            asyncServer$b = null;
            Object object2 = this.val$cancel;
            boolean bl = ((n)object2).isCancelled();
            if (bl) {
                return;
            }
            object2 = this.val$cancel;
            object = this.val$callback;
            ((AsyncServer$b)object2).g = object;
            n8 = 0;
            object = null;
            try {
                ((AsyncServer$b)object2).f = socketChannel = SocketChannel.open();
            }
            catch (Throwable throwable) {
                socketChannel = null;
                break block6;
            }
            try {
                ((SelectableChannel)socketChannel).configureBlocking(false);
                object2 = this.this$0;
                object2 = AsyncServer.e((AsyncServer)object2);
                object2 = ((x)object2).d();
                int n9 = 8;
                object = socketChannel.register((Selector)object2, n9);
                object2 = this.val$cancel;
                ((SelectionKey)object).attach(object2);
                object2 = this.val$address;
                socketChannel.connect((SocketAddress)object2);
                return;
            }
            catch (Throwable throwable) {}
        }
        if (object != null) {
            ((SelectionKey)object).cancel();
        }
        n8 = 1;
        object = new Closeable[n8];
        object[0] = socketChannel;
        d.a((Closeable[])object);
        asyncServer$b = this.val$cancel;
        object = new RuntimeException((Throwable)var2_5);
        asyncServer$b.G((Exception)object);
    }
}

