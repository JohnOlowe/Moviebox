/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import bv.a;
import bv.d;
import com.transsion.transfer.androidasync.p;

public abstract class q
implements p {
    private boolean a;
    a b;
    d c;

    public d I() {
        return this.c;
    }

    public final a L() {
        return this.b;
    }

    protected void M(Exception exception) {
        boolean bl = this.a;
        if (bl) {
            return;
        }
        this.a = bl = true;
        a a9 = this.L();
        if (a9 != null) {
            a9 = this.L();
            a9.g(exception);
        }
    }

    public final void s(a a9) {
        this.b = a9;
    }

    public void t(d d9) {
        this.c = d9;
    }

    public String v() {
        return null;
    }
}

