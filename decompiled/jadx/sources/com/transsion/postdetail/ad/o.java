package com.transsion.postdetail.ad;

import com.hisavana.mediation.ad.TMediaView;

/* compiled from: source */
public final /* synthetic */ class o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TMediaView f57547a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BaseVideoAdHelper f57548b;

    public /* synthetic */ o(TMediaView tMediaView, BaseVideoAdHelper baseVideoAdHelper) {
        this.f57547a = tMediaView;
        this.f57548b = baseVideoAdHelper;
    }

    public final void run() {
        BaseVideoAdHelper.m1(this.f57547a, this.f57548b);
    }
}
