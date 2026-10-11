/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync;

import bv.a;
import com.transsion.transfer.androidasync.AsyncSSLSocketWrapper;
import com.transsion.transfer.androidasync.ByteBufferList;

class AsyncSSLSocketWrapper$e
implements a {
    final /* synthetic */ AsyncSSLSocketWrapper a;

    AsyncSSLSocketWrapper$e(AsyncSSLSocketWrapper asyncSSLSocketWrapper) {
        this.a = asyncSSLSocketWrapper;
    }

    public void g(Exception exception) {
        Object object = this.a;
        boolean bl = ((AsyncSSLSocketWrapper)object).p;
        if (bl) {
            return;
        }
        ((AsyncSSLSocketWrapper)object).p = bl = true;
        ((AsyncSSLSocketWrapper)object).q = exception;
        object = ((AsyncSSLSocketWrapper)object).r;
        boolean bl2 = ((ByteBufferList)object).r();
        if (!bl2 && (object = this.a.u) != null) {
            object.g(exception);
        }
    }
}

