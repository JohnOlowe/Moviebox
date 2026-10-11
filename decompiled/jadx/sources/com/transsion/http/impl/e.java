package com.transsion.http.impl;

import java.io.File;

/* compiled from: source */
class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ String f55003a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ File f55004b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ DownloadCallback f55005c;

    e(DownloadCallback downloadCallback, String str, File file) {
        this.f55005c = downloadCallback;
        this.f55003a = str;
        this.f55004b = file;
    }

    public void run() {
        this.f55005c.B(this.f55003a, this.f55004b);
    }
}
