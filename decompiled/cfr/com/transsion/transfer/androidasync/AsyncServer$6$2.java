/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import com.transsion.transfer.androidasync.AsyncServer$6;
import com.transsion.transfer.androidasync.future.w;

class AsyncServer$6$2
implements Runnable {
    final /* synthetic */ AsyncServer$6 this$1;
    final /* synthetic */ Exception val$e;

    AsyncServer$6$2(AsyncServer$6 asyncServer$6, Exception exception) {
        this.this$1 = asyncServer$6;
        this.val$e = exception;
    }

    public void run() {
        w w8 = this.this$1.val$ret;
        Exception exception = this.val$e;
        w8.H(exception, null);
    }
}

