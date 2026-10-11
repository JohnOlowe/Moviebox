package com.transsion.transfer.androidasync.http;

import com.transsion.transfer.androidasync.http.AsyncHttpClient;
import dv.a;

/* compiled from: source */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AsyncHttpClient.b f67458a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ j f67459b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f67460c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ AsyncHttpClient.h f67461d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ a f67462e;

    public /* synthetic */ d(AsyncHttpClient.b bVar, j jVar, int i11, AsyncHttpClient.h hVar, a aVar) {
        this.f67458a = bVar;
        this.f67459b = jVar;
        this.f67460c = i11;
        this.f67461d = hVar;
        this.f67462e = aVar;
    }

    public final void run() {
        this.f67458a.W(this.f67459b, this.f67460c, this.f67461d, this.f67462e);
    }
}
