/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import bv.b;
import com.transsion.transfer.androidasync.AsyncServer;
import com.transsion.transfer.androidasync.future.w;
import com.transsion.transfer.androidasync.h;
import java.io.IOException;
import java.nio.channels.SocketChannel;

class AsyncServer$b
extends w {
    SocketChannel f;
    b g;
    final /* synthetic */ AsyncServer h;

    private AsyncServer$b(AsyncServer asyncServer) {
        this.h = asyncServer;
    }

    /* synthetic */ AsyncServer$b(AsyncServer asyncServer, h h9) {
        this(asyncServer);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected void cancelCleanup() {
        super.cancelCleanup();
        try {
            SocketChannel socketChannel = this.f;
            if (socketChannel == null) return;
            socketChannel.close();
            return;
        }
        catch (IOException iOException) {
            return;
        }
    }
}

