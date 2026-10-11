/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import bv.j;
import com.transsion.transfer.androidasync.AsyncSSLSocketWrapper;

class AsyncSSLSocketWrapper$7
implements Runnable {
    final /* synthetic */ AsyncSSLSocketWrapper this$0;

    AsyncSSLSocketWrapper$7(AsyncSSLSocketWrapper asyncSSLSocketWrapper) {
        this.this$0 = asyncSSLSocketWrapper;
    }

    public void run() {
        j j8 = this.this$0.l;
        if (j8 != null) {
            j8.a();
        }
    }
}

