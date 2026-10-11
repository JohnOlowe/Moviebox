package com.transsion.http.impl;

import android.graphics.Bitmap;

/* compiled from: source */
class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ int f54997a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ Throwable f54998b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ BitmapCallback f54999c;

    c(BitmapCallback bitmapCallback, int i11, Throwable th2) {
        this.f54999c = bitmapCallback;
        this.f54997a = i11;
        this.f54998b = th2;
    }

    public void run() {
        this.f54999c.y(this.f54997a, (Bitmap) null, this.f54998b);
    }
}
