package com.transsion.http.impl;

import java.io.UnsupportedEncodingException;

/* compiled from: source */
class o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ byte[] f55029a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ int f55030b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ Throwable f55031c;

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ StringCallback f55032d;

    o(StringCallback stringCallback, byte[] bArr, int i11, Throwable th2) {
        this.f55032d = stringCallback;
        this.f55029a = bArr;
        this.f55030b = i11;
        this.f55031c = th2;
    }

    public void run() {
        try {
            this.f55032d.h(new m(this, StringCallback.w(this.f55029a, "UTF-8")));
        } catch (UnsupportedEncodingException e11) {
            this.f55032d.h(new n(this, e11));
        }
    }
}
