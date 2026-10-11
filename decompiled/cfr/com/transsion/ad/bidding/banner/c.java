/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.banner;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.transsion.ad.bidding.banner.BiddingBuyOutBannerView;

public final class c
implements View.OnClickListener {
    public final /* synthetic */ BiddingBuyOutBannerView a;
    public final /* synthetic */ AppCompatImageView b;

    public /* synthetic */ c(BiddingBuyOutBannerView biddingBuyOutBannerView, AppCompatImageView appCompatImageView) {
        this.a = biddingBuyOutBannerView;
        this.b = appCompatImageView;
    }

    public final void onClick(View view) {
        BiddingBuyOutBannerView biddingBuyOutBannerView = this.a;
        AppCompatImageView appCompatImageView = this.b;
        BiddingBuyOutBannerView.j(biddingBuyOutBannerView, appCompatImageView, view);
    }
}

