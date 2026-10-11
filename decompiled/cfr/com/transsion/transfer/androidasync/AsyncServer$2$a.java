/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import com.transsion.transfer.androidasync.AsyncServer$2;
import com.transsion.transfer.androidasync.i;
import com.transsion.transfer.androidasync.util.d;
import com.transsion.transfer.androidasync.y;
import java.io.Closeable;
import java.nio.channels.SelectionKey;
import java.nio.channels.ServerSocketChannel;

class AsyncServer$2$a
implements i {
    final /* synthetic */ ServerSocketChannel a;
    final /* synthetic */ y b;
    final /* synthetic */ SelectionKey c;
    final /* synthetic */ AsyncServer.2 d;

    AsyncServer$2$a(AsyncServer.2 var1_1, ServerSocketChannel serverSocketChannel, y y8, SelectionKey selectionKey) {
        this.d = var1_1;
        this.a = serverSocketChannel;
        this.b = y8;
        this.c = selectionKey;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void stop() {
        Object object = this.b;
        int n8 = 1;
        Closeable[] closeableArray = new Closeable[n8];
        closeableArray[0] = object;
        com.transsion.transfer.androidasync.util.d.a(closeableArray);
        try {
            object = this.c;
        }
        catch (Exception exception) {
            return;
        }
        ((SelectionKey)object).cancel();
    }
}

