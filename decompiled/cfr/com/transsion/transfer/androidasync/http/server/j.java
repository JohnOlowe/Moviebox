/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http.server;

import bv.a;
import com.transsion.transfer.androidasync.http.server.k;
import java.io.InputStream;

public final class j
implements a {
    public final /* synthetic */ k a;
    public final /* synthetic */ InputStream b;

    public /* synthetic */ j(k k8, InputStream inputStream) {
        this.a = k8;
        this.b = inputStream;
    }

    public final void g(Exception exception) {
        k k8 = this.a;
        InputStream inputStream = this.b;
        k.h(k8, inputStream, exception);
    }
}

