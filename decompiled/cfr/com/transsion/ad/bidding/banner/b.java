/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.banner;

import android.view.View;
import com.transsion.ad.bidding.banner.BiddingBuyOutBannerView;
import kotlin.jvm.functions.Function1;

public final class b
implements Function1 {
    public final /* synthetic */ BiddingBuyOutBannerView a;

    public /* synthetic */ b(BiddingBuyOutBannerView biddingBuyOutBannerView) {
        this.a = biddingBuyOutBannerView;
    }

    public final Object invoke(Object object) {
        BiddingBuyOutBannerView biddingBuyOutBannerView = this.a;
        object = (View)object;
        return BiddingBuyOutBannerView.k(biddingBuyOutBannerView, (View)object);
    }
}

