/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import bv.a;
import com.transsion.transfer.androidasync.ByteBufferList;
import com.transsion.transfer.androidasync.http.HybiParser;
import com.transsion.transfer.androidasync.http.b0$b;
import com.transsion.transfer.androidasync.http.b0$c;
import com.transsion.transfer.androidasync.http.f0;
import com.transsion.transfer.androidasync.n;
import com.transsion.transfer.androidasync.p;

class f0$a
extends HybiParser {
    final /* synthetic */ f0 y;

    f0$a(f0 f02, p p8) {
        this.y = f02;
        super(p8);
    }

    protected void A(String string2) {
        f0.k(this.y);
    }

    protected void B(String string2) {
        b0$b b0$b = f0.m(this.y);
        if (b0$b != null) {
            b0$b = f0.m(this.y);
            b0$b.a(string2);
        }
    }

    protected void H(Exception exception) {
        a a9 = this.y.f;
        if (a9 != null) {
            a9.g(exception);
        }
    }

    protected void J(byte[] byArray) {
        n n8 = this.y.c;
        ByteBufferList byteBufferList = new ByteBufferList(byArray);
        n8.l(byteBufferList);
    }

    protected void x(int n8, String string2) {
        f0.q(this.y).close();
    }

    protected void y(String string2) {
        b0$c b0$c = f0.r(this.y);
        if (b0$c != null) {
            b0$c = f0.r(this.y);
            b0$c.a(string2);
        }
    }

    protected void z(byte[] byArray) {
        f0 f02 = this.y;
        ByteBufferList byteBufferList = new ByteBufferList(byArray);
        f0.u(f02, byteBufferList);
    }
}

