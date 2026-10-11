/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.net;

import com.transsion.baselib.net.AppLifeStatusInterceptor;

public final class c
implements Runnable {
    public final /* synthetic */ String a;

    public /* synthetic */ c(String string2) {
        this.a = string2;
    }

    public final void run() {
        AppLifeStatusInterceptor.b(this.a);
    }
}

