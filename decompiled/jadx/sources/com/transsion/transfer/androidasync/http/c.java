package com.transsion.transfer.androidasync.http;

import com.transsion.transfer.androidasync.future.w;
import com.transsion.transfer.androidasync.http.AsyncHttpClient;
import dv.a;

/* compiled from: source */
public final /* synthetic */ class c implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w f67453a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AsyncHttpClient.k f67454b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ j f67455c;

    public /* synthetic */ c(w wVar, AsyncHttpClient.k kVar, j jVar) {
        this.f67453a = wVar;
        this.f67454b = kVar;
        this.f67455c = jVar;
    }

    public final void a(Exception exc, k kVar) {
        AsyncHttpClient.G(this.f67453a, this.f67454b, this.f67455c, exc, kVar);
    }
}
