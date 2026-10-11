/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.transsion.ad.bidding.base.AbsBiddingActivity;

public final class o
implements View.OnClickListener {
    public final /* synthetic */ AbsBiddingActivity a;
    public final /* synthetic */ AppCompatImageView b;

    public /* synthetic */ o(AbsBiddingActivity absBiddingActivity, AppCompatImageView appCompatImageView) {
        this.a = absBiddingActivity;
        this.b = appCompatImageView;
    }

    public final void onClick(View view) {
        AbsBiddingActivity absBiddingActivity = this.a;
        AppCompatImageView appCompatImageView = this.b;
        AbsBiddingActivity.R(absBiddingActivity, appCompatImageView, view);
    }
}

