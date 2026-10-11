package com.transsion.transfer.androidasync.http;

import com.transsion.transfer.androidasync.future.w;
import dv.b;

/* compiled from: source */
public final /* synthetic */ class a implements dv.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AsyncHttpClient f67445a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ b f67446b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ w f67447c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ fv.a f67448d;

    public /* synthetic */ a(AsyncHttpClient asyncHttpClient, b bVar, w wVar, fv.a aVar) {
        this.f67445a = asyncHttpClient;
        this.f67446b = bVar;
        this.f67447c = wVar;
        this.f67448d = aVar;
    }

    public final void a(Exception exc, k kVar) {
        this.f67445a.F(this.f67446b, this.f67447c, this.f67448d, exc, kVar);
    }
}
