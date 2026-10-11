/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http.server;

import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.http.server.k;

public final class f
implements Runnable {
    public final /* synthetic */ k a;
    public final /* synthetic */ ByteBufferList b;
    public final /* synthetic */ String c;

    public /* synthetic */ f(k k8, ByteBufferList byteBufferList, String string2) {
        this.a = k8;
        this.b = byteBufferList;
        this.c = string2;
    }

    public final void run() {
        k k8 = this.a;
        ByteBufferList byteBufferList = this.b;
        String string2 = this.c;
        k.j(k8, byteBufferList, string2);
    }
}

