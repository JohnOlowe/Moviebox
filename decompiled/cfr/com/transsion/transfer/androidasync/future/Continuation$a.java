/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.future;

import bv.a;
import com.transsion.transfer.androidasync.future.Continuation;

class Continuation$a
implements a {
    boolean a;
    final /* synthetic */ Continuation b;

    Continuation$a(Continuation continuation) {
        this.b = continuation;
    }

    public void g(Exception exception) {
        boolean bl = this.a;
        if (bl) {
            return;
        }
        this.a = bl = true;
        Continuation continuation = this.b;
        Continuation.b(continuation, false);
        if (exception == null) {
            Continuation.c(this.b);
            return;
        }
        this.b.reportCompleted(exception);
    }
}

