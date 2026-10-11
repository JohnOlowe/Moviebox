/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import bv.d;
import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.p;
import com.transsion.transfer.androidasync.s;

class a0$f
implements d {
    final /* synthetic */ s a;

    a0$f(s s8) {
        this.a = s8;
    }

    public void F(p p8, ByteBufferList byteBufferList) {
        s s8 = this.a;
        s8.l(byteBufferList);
        int n8 = byteBufferList.C();
        if (n8 > 0) {
            p8.pause();
        }
    }
}

