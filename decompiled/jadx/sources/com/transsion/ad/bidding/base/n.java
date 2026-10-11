package com.transsion.ad.bidding.base;

/* compiled from: source */
public final /* synthetic */ class n implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AbsBiddingActivity f51238a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f51239b;

    public /* synthetic */ n(AbsBiddingActivity absBiddingActivity, String str) {
        this.f51238a = absBiddingActivity;
        this.f51239b = str;
    }

    public final void run() {
        AbsBiddingActivity.D0(this.f51238a, this.f51239b);
    }
}
