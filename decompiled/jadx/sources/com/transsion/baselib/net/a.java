package com.transsion.baselib.net;

/* compiled from: source */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f52558a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f52559b;

    public /* synthetic */ a(String str, String str2) {
        this.f52558a = str;
        this.f52559b = str2;
    }

    public final void run() {
        AppLifeStatusInterceptor.i(this.f52558a, this.f52559b);
    }
}
