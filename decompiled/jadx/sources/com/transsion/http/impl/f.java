package com.transsion.http.impl;

/* compiled from: source */
class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ String f55006a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ long f55007b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ long f55008c;

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ DownloadCallback f55009d;

    f(DownloadCallback downloadCallback, String str, long j11, long j12) {
        this.f55009d = downloadCallback;
        this.f55006a = str;
        this.f55007b = j11;
        this.f55008c = j12;
    }

    public void run() {
        this.f55009d.z(this.f55006a, this.f55007b, this.f55008c);
    }
}
