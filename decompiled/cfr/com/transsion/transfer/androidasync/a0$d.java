/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import bv.a;

class a0$d
implements a {
    boolean a;
    final /* synthetic */ a b;

    a0$d(a a9) {
        this.b = a9;
    }

    public void g(Exception exception) {
        boolean bl = this.a;
        if (bl) {
            return;
        }
        this.a = true;
        this.b.g(exception);
    }
}

