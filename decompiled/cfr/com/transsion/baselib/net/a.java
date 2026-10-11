/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.net;

import com.transsion.baselib.net.AppLifeStatusInterceptor;

public final class a
implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;

    public /* synthetic */ a(String string2, String string3) {
        this.a = string2;
        this.b = string3;
    }

    public final void run() {
        String string2 = this.a;
        String string3 = this.b;
        AppLifeStatusInterceptor.d(string2, string3);
    }
}

