package com.transsion.ad.bidding.base;

import androidx.appcompat.widget.AppCompatImageView;
import com.transsion.ad.bidding.base.AbsBiddingActivity;

/* compiled from: source */
public final /* synthetic */ class p implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AbsBiddingActivity f51242a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppCompatImageView f51243b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f51244c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f51245d;

    public /* synthetic */ p(AbsBiddingActivity absBiddingActivity, AppCompatImageView appCompatImageView, int i11, int i12) {
        this.f51242a = absBiddingActivity;
        this.f51243b = appCompatImageView;
        this.f51244c = i11;
        this.f51245d = i12;
    }

    public final void run() {
        AbsBiddingActivity.c.c(this.f51242a, this.f51243b, this.f51244c, this.f51245d);
    }
}
