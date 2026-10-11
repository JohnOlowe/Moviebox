/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import bv.d$a;
import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.http.l;
import com.transsion.transfer.androidasync.p;

class l$c
extends d$a {
    final /* synthetic */ l a;

    l$c(l l8) {
        this.a = l8;
    }

    public void F(p p8, ByteBufferList byteBufferList) {
        super.F(p8, byteBufferList);
        l.O(this.a).close();
    }
}

