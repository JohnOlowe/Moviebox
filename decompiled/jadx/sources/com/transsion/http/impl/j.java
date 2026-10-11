package com.transsion.http.impl;

/* compiled from: source */
class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ String f55018a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ l f55019b;

    j(l lVar, String str) {
        this.f55019b = lVar;
        this.f55018a = str;
    }

    public void run() {
        l lVar = this.f55019b;
        lVar.f55024c.y(lVar.f55023b, this.f55018a);
    }
}
