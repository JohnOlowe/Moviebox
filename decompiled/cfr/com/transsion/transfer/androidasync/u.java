/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.n;
import com.transsion.transfer.androidasync.s;

public abstract class u
extends n {
    public u(s s8) {
        super(s8);
        this.q(0);
    }

    protected void j(ByteBufferList byteBufferList) {
        ByteBufferList byteBufferList2 = this.s(byteBufferList);
        if (byteBufferList2 != byteBufferList) {
            byteBufferList.B();
            byteBufferList2.f(byteBufferList);
        }
    }

    public abstract ByteBufferList s(ByteBufferList var1);
}

