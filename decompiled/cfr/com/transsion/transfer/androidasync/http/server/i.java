/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http.server;

import com.transsion.transfer.androidasync.http.server.k;
import java.io.InputStream;

public final class i
implements Runnable {
    public final /* synthetic */ k a;
    public final /* synthetic */ InputStream b;

    public /* synthetic */ i(k k8, InputStream inputStream) {
        this.a = k8;
        this.b = inputStream;
    }

    public final void run() {
        k k8 = this.a;
        InputStream inputStream = this.b;
        k.f(k8, inputStream);
    }
}

