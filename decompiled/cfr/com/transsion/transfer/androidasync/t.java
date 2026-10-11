/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import bv.a;
import bv.d;
import com.transsion.transfer.androidasync.AsyncServer;
import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.a0;
import com.transsion.transfer.androidasync.p;
import com.transsion.transfer.androidasync.q;
import com.transsion.transfer.androidasync.t$a;

public class t
extends q
implements p,
d {
    private p d;
    private int e;
    boolean f;

    public void F(p p8, ByteBufferList byteBufferList) {
        int n8 = this.f;
        if (n8 != 0) {
            byteBufferList.B();
            return;
        }
        if (byteBufferList != null) {
            n8 = this.e;
            int n9 = byteBufferList.C();
            this.e = n8 += n9;
        }
        a0.a(this, byteBufferList);
        if (byteBufferList != null) {
            n8 = this.e;
            int n10 = byteBufferList.C();
            this.e = n8 -= n10;
        }
    }

    public void N(p p8) {
        Object object = this.d;
        if (object != null) {
            object.t(null);
        }
        this.d = p8;
        p8.t(this);
        p8 = this.d;
        object = new t$a(this);
        p8.s((a)object);
    }

    public AsyncServer a() {
        return this.d.a();
    }

    public void close() {
        boolean bl;
        this.f = bl = true;
        p p8 = this.d;
        if (p8 != null) {
            p8.close();
        }
    }

    public boolean isPaused() {
        return this.d.isPaused();
    }

    public void pause() {
        this.d.pause();
    }

    public void resume() {
        this.d.resume();
    }

    public String v() {
        p p8 = this.d;
        if (p8 == null) {
            return null;
        }
        return p8.v();
    }
}

