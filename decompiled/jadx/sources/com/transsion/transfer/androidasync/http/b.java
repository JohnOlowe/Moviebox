package com.transsion.transfer.androidasync.http;

import com.transsion.transfer.androidasync.future.g;
import com.transsion.transfer.androidasync.future.w;

/* compiled from: source */
public final /* synthetic */ class b implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AsyncHttpClient f67449a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ dv.b f67450b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ w f67451c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ k f67452d;

    public /* synthetic */ b(AsyncHttpClient asyncHttpClient, dv.b bVar, w wVar, k kVar) {
        this.f67449a = asyncHttpClient;
        this.f67450b = bVar;
        this.f67451c = wVar;
        this.f67452d = kVar;
    }

    public final void a(Exception exc, Object obj) {
        this.f67449a.E(this.f67450b, this.f67451c, this.f67452d, exc, obj);
    }
}
