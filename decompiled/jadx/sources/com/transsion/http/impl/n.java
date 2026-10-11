package com.transsion.http.impl;

import java.io.UnsupportedEncodingException;

/* compiled from: source */
class n implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ UnsupportedEncodingException f55027a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ o f55028b;

    n(o oVar, UnsupportedEncodingException unsupportedEncodingException) {
        this.f55028b = oVar;
        this.f55027a = unsupportedEncodingException;
    }

    public void run() {
        o oVar = this.f55028b;
        oVar.f55032d.x(oVar.f55030b, (String) null, this.f55027a.getCause());
    }
}
