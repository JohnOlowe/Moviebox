package com.transsion.transfer.androidasync.http;

import android.net.Uri;
import com.transsion.transfer.androidasync.future.d;
import com.transsion.transfer.androidasync.http.g;

/* compiled from: source */
public final /* synthetic */ class p implements d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t f67544a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ g.a f67545b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Uri f67546c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f67547d;

    public /* synthetic */ p(t tVar, g.a aVar, Uri uri, int i11) {
        this.f67544a = tVar;
        this.f67545b = aVar;
        this.f67546c = uri;
        this.f67547d = i11;
    }

    public final void a(Exception exc) {
        this.f67544a.u(this.f67545b, this.f67546c, this.f67547d, exc);
    }
}
