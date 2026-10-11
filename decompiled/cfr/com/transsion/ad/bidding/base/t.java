/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import android.view.View;
import com.transsion.ad.bidding.base.AbsBiddingBuyOutView;

public final class t
implements View.OnClickListener {
    public final /* synthetic */ AbsBiddingBuyOutView a;

    public /* synthetic */ t(AbsBiddingBuyOutView absBiddingBuyOutView) {
        this.a = absBiddingBuyOutView;
    }

    public final void onClick(View view) {
        AbsBiddingBuyOutView.b(this.a, view);
    }
}

