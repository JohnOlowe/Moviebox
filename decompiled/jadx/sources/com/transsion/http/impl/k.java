package com.transsion.http.impl;

import java.io.UnsupportedEncodingException;

/* compiled from: source */
class k implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ UnsupportedEncodingException f55020a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ l f55021b;

    k(l lVar, UnsupportedEncodingException unsupportedEncodingException) {
        this.f55021b = lVar;
        this.f55020a = unsupportedEncodingException;
    }

    public void run() {
        l lVar = this.f55021b;
        lVar.f55024c.x(lVar.f55023b, (String) null, this.f55020a.getCause());
    }
}
