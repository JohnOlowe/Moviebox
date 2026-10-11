package com.transsion.ad.bidding.base;

import com.hisavana.common.bean.TAdErrorCode;

/* compiled from: source */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AbsAdBidding f51222a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TAdErrorCode f51223b;

    public /* synthetic */ e(AbsAdBidding absAdBidding, TAdErrorCode tAdErrorCode) {
        this.f51222a = absAdBidding;
        this.f51223b = tAdErrorCode;
    }

    public final void run() {
        AbsAdBidding.A0(this.f51222a, this.f51223b);
    }
}
