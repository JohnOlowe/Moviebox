package com.transsion.ad.bidding.base;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;

/* compiled from: source */
public final /* synthetic */ class o implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AbsBiddingActivity f51240a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppCompatImageView f51241b;

    public /* synthetic */ o(AbsBiddingActivity absBiddingActivity, AppCompatImageView appCompatImageView) {
        this.f51240a = absBiddingActivity;
        this.f51241b = appCompatImageView;
    }

    public final void onClick(View view) {
        AbsBiddingActivity.T0(this.f51240a, this.f51241b, view);
    }
}
