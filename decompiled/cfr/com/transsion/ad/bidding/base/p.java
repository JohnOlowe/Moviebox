/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import androidx.appcompat.widget.AppCompatImageView;
import com.transsion.ad.bidding.base.AbsBiddingActivity;
import com.transsion.ad.bidding.base.AbsBiddingActivity$c;

public final class p
implements Runnable {
    public final /* synthetic */ AbsBiddingActivity a;
    public final /* synthetic */ AppCompatImageView b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ p(AbsBiddingActivity absBiddingActivity, AppCompatImageView appCompatImageView, int n8, int n9) {
        this.a = absBiddingActivity;
        this.b = appCompatImageView;
        this.c = n8;
        this.d = n9;
    }

    public final void run() {
        AbsBiddingActivity absBiddingActivity = this.a;
        AppCompatImageView appCompatImageView = this.b;
        int n8 = this.c;
        int n9 = this.d;
        AbsBiddingActivity$c.a(absBiddingActivity, appCompatImageView, n8, n9);
    }
}

