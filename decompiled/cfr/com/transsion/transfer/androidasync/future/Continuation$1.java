/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.future;

import com.transsion.transfer.androidasync.future.Continuation;
import com.transsion.transfer.androidasync.future.a;

class Continuation$1
implements Runnable {
    final /* synthetic */ Continuation this$0;
    final /* synthetic */ a val$cancel;

    Continuation$1(Continuation continuation, a a9) {
        this.this$0 = continuation;
        this.val$cancel = a9;
    }

    public void run() {
        this.val$cancel.cancel();
    }
}

