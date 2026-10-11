package com.transsion.baselib.net;

/* compiled from: source */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f52560a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f52561b;

    public /* synthetic */ b(String str, String str2) {
        this.f52560a = str;
        this.f52561b = str2;
    }

    public final void run() {
        AppLifeStatusInterceptor.j(this.f52560a, this.f52561b);
    }
}
