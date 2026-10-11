/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import com.transsion.transfer.androidasync.http.f0;

public final class c0
implements Runnable {
    public final /* synthetic */ f0 a;
    public final /* synthetic */ String b;

    public /* synthetic */ c0(f0 f02, String string2) {
        this.a = f02;
        this.b = string2;
    }

    public final void run() {
        f0 f02 = this.a;
        String string2 = this.b;
        f0.g(f02, string2);
    }
}

