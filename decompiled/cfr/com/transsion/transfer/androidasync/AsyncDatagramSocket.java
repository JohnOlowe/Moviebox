/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import android.support.v4.media.session.c;
import com.transsion.transfer.androidasync.AsyncDatagramSocket$1;
import com.transsion.transfer.androidasync.AsyncDatagramSocket$2;
import com.transsion.transfer.androidasync.AsyncNetworkSocket;
import com.transsion.transfer.androidasync.AsyncServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;

public class AsyncDatagramSocket
extends AsyncNetworkSocket {
    public void F(String object, int n8, ByteBuffer byteBuffer) {
        Runnable runnable2;
        Object object2 = this.a().o();
        if (object2 != (runnable2 = Thread.currentThread())) {
            object2 = this.a();
            runnable2 = new AsyncDatagramSocket$1(this, (String)object, n8, byteBuffer);
            ((AsyncServer)object2).H(runnable2);
            return;
        }
        try {
            object = this.j();
        }
        catch (IOException iOException) {
            return;
        }
        c.a(object);
        throw null;
    }

    public void H(InetSocketAddress object, ByteBuffer byteBuffer) {
        Runnable runnable2;
        Object object2 = this.a().o();
        if (object2 != (runnable2 = Thread.currentThread())) {
            object2 = this.a();
            runnable2 = new AsyncDatagramSocket$2(this, (InetSocketAddress)object, byteBuffer);
            ((AsyncServer)object2).H(runnable2);
            return;
        }
        try {
            object = this.j();
        }
        catch (IOException iOException) {
            return;
        }
        c.a(object);
        throw null;
    }
}

