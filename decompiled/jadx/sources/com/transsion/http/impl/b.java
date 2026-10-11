package com.transsion.http.impl;

/* compiled from: source */
class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ byte[] f54994a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ int f54995b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ BitmapCallback f54996c;

    b(BitmapCallback bitmapCallback, byte[] bArr, int i11) {
        this.f54996c = bitmapCallback;
        this.f54994a = bArr;
        this.f54995b = i11;
    }

    public void run() {
        this.f54996c.h(new a(this, this.f54996c.x(this.f54994a)));
    }
}
