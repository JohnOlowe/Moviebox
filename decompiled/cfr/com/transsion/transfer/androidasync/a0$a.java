/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import bv.a;
import bv.j;
import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.s;

class a0$a
implements j {
    final /* synthetic */ s a;
    final /* synthetic */ ByteBufferList b;
    final /* synthetic */ a c;

    a0$a(s s8, ByteBufferList byteBufferList, a a9) {
        this.a = s8;
        this.b = byteBufferList;
        this.c = a9;
    }

    public void a() {
        Object object = this.a;
        ByteBufferList byteBufferList = this.b;
        object.l(byteBufferList);
        object = this.b;
        int n8 = ((ByteBufferList)object).C();
        if (n8 == 0 && (object = this.c) != null) {
            object = this.a;
            byteBufferList = null;
            object.o(null);
            object = this.c;
            object.g(null);
        }
    }
}

