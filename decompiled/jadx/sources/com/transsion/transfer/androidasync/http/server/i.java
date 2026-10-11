package com.transsion.transfer.androidasync.http.server;

import java.io.InputStream;

/* compiled from: source */
public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f67592a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ InputStream f67593b;

    public /* synthetic */ i(k kVar, InputStream inputStream) {
        this.f67592a = kVar;
        this.f67593b = inputStream;
    }

    public final void run() {
        this.f67592a.B(this.f67593b);
    }
}
