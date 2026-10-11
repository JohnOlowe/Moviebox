/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import com.transsion.transfer.androidasync.http.f0;

public final class d0
implements Runnable {
    public final /* synthetic */ f0 a;
    public final /* synthetic */ byte[] b;

    public /* synthetic */ d0(f0 f02, byte[] byArray) {
        this.a = f02;
        this.b = byArray;
    }

    public final void run() {
        f0 f02 = this.a;
        byte[] byArray = this.b;
        f0.j(f02, byArray);
    }
}

