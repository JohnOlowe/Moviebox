package com.transsion.http.impl;

import java.io.UnsupportedEncodingException;

/* compiled from: source */
class l implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ byte[] f55022a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ int f55023b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ StringCallback f55024c;

    l(StringCallback stringCallback, byte[] bArr, int i11) {
        this.f55024c = stringCallback;
        this.f55022a = bArr;
        this.f55023b = i11;
    }

    public void run() {
        try {
            this.f55024c.h(new j(this, StringCallback.w(this.f55022a, "UTF-8")));
        } catch (UnsupportedEncodingException e11) {
            this.f55024c.h(new k(this, e11));
        }
    }
}
