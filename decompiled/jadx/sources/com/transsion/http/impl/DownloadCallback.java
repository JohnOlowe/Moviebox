package com.transsion.http.impl;

import java.io.File;

/* compiled from: source */
public abstract class DownloadCallback extends q {

    /* renamed from: e  reason: collision with root package name */
    private long f54990e;

    /* renamed from: f  reason: collision with root package name */
    private long f54991f = 300;

    public void A(int i11, String str, File file) {
        h(new e(this, str, file));
    }

    public abstract void B(String str, File file);

    public void w(int i11, String str, String str2) {
        h(new d(this, str, str2));
    }

    public abstract void x(String str, String str2);

    public void y(int i11, String str, long j11, long j12) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f54990e >= this.f54991f) {
            this.f54990e = currentTimeMillis;
            h(new f(this, str, j11, j12));
        }
    }

    public abstract void z(String str, long j11, long j12);

    public void s(int i11, byte[] bArr) {
    }

    public void m(int i11, byte[] bArr, Throwable th2) {
    }
}
