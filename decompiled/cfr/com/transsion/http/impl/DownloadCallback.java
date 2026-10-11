/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.http.impl;

import com.transsion.http.impl.d;
import com.transsion.http.impl.e;
import com.transsion.http.impl.f;
import com.transsion.http.impl.q;
import java.io.File;

public abstract class DownloadCallback
extends q {
    private long e;
    private long f = 300L;

    public void A(int n8, String string2, File file) {
        e e9 = new e(this, string2, file);
        this.h(e9);
    }

    public abstract void B(String var1, File var2);

    public void m(int n8, byte[] byArray, Throwable throwable) {
    }

    public void s(int n8, byte[] byArray) {
    }

    public void w(int n8, String string2, String string3) {
        d d9 = new d(this, string2, string3);
        this.h(d9);
    }

    public abstract void x(String var1, String var2);

    public void y(int n8, String string2, long l8, long l9) {
        long l10 = System.currentTimeMillis();
        long l11 = this.e;
        long l12 = this.f;
        long l13 = (l11 = l10 - l11) - l12;
        n8 = l13 == 0L ? 0 : (l13 < 0L ? -1 : 1);
        if (n8 >= 0) {
            this.e = l10;
            f f9 = new f(this, string2, l8, l9);
            this.h(f9);
        }
    }

    public abstract void z(String var1, long var2, long var4);
}

