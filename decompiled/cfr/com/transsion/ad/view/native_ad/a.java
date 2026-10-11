/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.view.native_ad;

import android.view.View;
import com.transsion.ad.view.native_ad.BiddingBuyOutNativeView;
import kotlin.jvm.functions.Function1;

public final class a
implements Function1 {
    public final /* synthetic */ BiddingBuyOutNativeView a;

    public /* synthetic */ a(BiddingBuyOutNativeView biddingBuyOutNativeView) {
        this.a = biddingBuyOutNativeView;
    }

    public final Object invoke(Object object) {
        BiddingBuyOutNativeView biddingBuyOutNativeView = this.a;
        object = (View)object;
        return BiddingBuyOutNativeView.j(biddingBuyOutNativeView, (View)object);
    }
}

