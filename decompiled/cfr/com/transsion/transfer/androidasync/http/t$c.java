/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import bv.d$a;
import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.http.t;
import com.transsion.transfer.androidasync.j;
import com.transsion.transfer.androidasync.p;

class t$c
extends d$a {
    final /* synthetic */ j a;
    final /* synthetic */ t b;

    t$c(t t8, j j8) {
        this.b = t8;
        this.a = j8;
    }

    public void F(p p8, ByteBufferList byteBufferList) {
        super.F(p8, byteBufferList);
        byteBufferList.B();
        this.a.p(null);
        this.a.close();
    }
}

