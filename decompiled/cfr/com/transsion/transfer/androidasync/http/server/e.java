/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http.server;

import bv.a;
import com.transsion.transfer.androidasync.http.server.k;

public final class e
implements a {
    public final /* synthetic */ k a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ e(k k8, boolean bl) {
        this.a = k8;
        this.b = bl;
    }

    public final void g(Exception exception) {
        k k8 = this.a;
        boolean bl = this.b;
        k.m(k8, bl, exception);
    }
}

