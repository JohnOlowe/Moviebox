package com.transsion.http.impl;

/* compiled from: source */
class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ String f55000a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ String f55001b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ DownloadCallback f55002c;

    d(DownloadCallback downloadCallback, String str, String str2) {
        this.f55002c = downloadCallback;
        this.f55000a = str;
        this.f55001b = str2;
    }

    public void run() {
        this.f55002c.x(this.f55000a, this.f55001b);
    }
}
