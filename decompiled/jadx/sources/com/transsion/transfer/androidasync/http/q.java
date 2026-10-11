package com.transsion.transfer.androidasync.http;

import android.net.Uri;
import com.transsion.transfer.androidasync.future.g;
import com.transsion.transfer.androidasync.http.g;
import com.transsion.transfer.androidasync.j;

/* compiled from: source */
public final /* synthetic */ class q implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t f67548a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ g.a f67549b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Uri f67550c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f67551d;

    public /* synthetic */ q(t tVar, g.a aVar, Uri uri, int i11) {
        this.f67548a = tVar;
        this.f67549b = aVar;
        this.f67550c = uri;
        this.f67551d = i11;
    }

    public final void a(Exception exc, Object obj) {
        this.f67548a.v(this.f67549b, this.f67550c, this.f67551d, exc, (j) obj);
    }
}
