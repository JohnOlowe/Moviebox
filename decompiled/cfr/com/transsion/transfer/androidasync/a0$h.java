/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import bv.a;
import com.transsion.transfer.androidasync.p;
import com.transsion.transfer.androidasync.s;

class a0$h
implements a {
    boolean a;
    final /* synthetic */ p b;
    final /* synthetic */ s c;
    final /* synthetic */ a d;

    a0$h(p p8, s s8, a a9) {
        this.b = p8;
        this.c = s8;
        this.d = a9;
    }

    public void g(Exception exception) {
        boolean bl = this.a;
        if (bl) {
            return;
        }
        this.a = true;
        this.b.t(null);
        this.b.s(null);
        this.c.p(null);
        this.c.o(null);
        this.d.g(exception);
    }
}

