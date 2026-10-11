/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import bv.b;
import com.transsion.transfer.androidasync.AsyncServer;
import com.transsion.transfer.androidasync.AsyncServer$b;
import com.transsion.transfer.androidasync.future.f;
import com.transsion.transfer.androidasync.future.g;
import com.transsion.transfer.androidasync.future.w;
import java.net.InetAddress;
import java.net.InetSocketAddress;

class AsyncServer$a
implements g {
    final /* synthetic */ b a;
    final /* synthetic */ w b;
    final /* synthetic */ InetSocketAddress c;
    final /* synthetic */ AsyncServer d;

    AsyncServer$a(AsyncServer asyncServer, b b9, w w8, InetSocketAddress inetSocketAddress) {
        this.d = asyncServer;
        this.a = b9;
        this.b = w8;
        this.c = inetSocketAddress;
    }

    public void b(Exception object, InetAddress object2) {
        if (object != null) {
            this.a.a((Exception)object, null);
            this.b.G((Exception)object);
            return;
        }
        object = this.b;
        AsyncServer asyncServer = this.d;
        int n8 = this.c.getPort();
        InetSocketAddress inetSocketAddress = new InetSocketAddress((InetAddress)object2, n8);
        object2 = this.a;
        object2 = (AsyncServer$b)asyncServer.l(inetSocketAddress, (b)object2);
        ((w)object).E((f)object2);
    }
}

