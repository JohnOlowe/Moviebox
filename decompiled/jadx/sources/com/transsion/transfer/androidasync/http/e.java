package com.transsion.transfer.androidasync.http;

import com.transsion.transfer.androidasync.http.AsyncHttpClient;
import dv.a;

/* compiled from: source */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AsyncHttpClient.b f67465a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ j f67466b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f67467c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ AsyncHttpClient.h f67468d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ a f67469e;

    public /* synthetic */ e(AsyncHttpClient.b bVar, j jVar, int i11, AsyncHttpClient.h hVar, a aVar) {
        this.f67465a = bVar;
        this.f67466b = jVar;
        this.f67467c = i11;
        this.f67468d = hVar;
        this.f67469e = aVar;
    }

    public final void run() {
        this.f67465a.X(this.f67466b, this.f67467c, this.f67468d, this.f67469e);
    }
}
