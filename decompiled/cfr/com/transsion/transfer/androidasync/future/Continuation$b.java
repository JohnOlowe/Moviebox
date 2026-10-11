/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.future;

import bv.a;
import com.transsion.transfer.androidasync.future.Continuation;
import com.transsion.transfer.androidasync.future.c;

class Continuation$b
implements bv.c {
    final /* synthetic */ c a;
    final /* synthetic */ Continuation b;

    Continuation$b(Continuation continuation, c c9) {
        this.b = continuation;
        this.a = c9;
    }

    public void onContinue(Continuation continuation, a a9) {
        this.a.get();
        a9.g(null);
    }
}

