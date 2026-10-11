package com.transsion.ad.bidding.base;

import java.util.List;

/* compiled from: source */
public final /* synthetic */ class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AbsAdBidding f51233a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f51234b;

    public /* synthetic */ j(AbsAdBidding absAdBidding, List list) {
        this.f51233a = absAdBidding;
        this.f51234b = list;
    }

    public final void run() {
        AbsAdBidding.B0(this.f51233a, this.f51234b);
    }
}
