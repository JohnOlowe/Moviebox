/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import android.view.View;
import com.transsion.ad.bidding.base.AbsBiddingBuyOutView;
import kotlin.jvm.functions.Function1;

public final class s
implements Function1 {
    public final /* synthetic */ AbsBiddingBuyOutView a;

    public /* synthetic */ s(AbsBiddingBuyOutView absBiddingBuyOutView) {
        this.a = absBiddingBuyOutView;
    }

    public final Object invoke(Object object) {
        AbsBiddingBuyOutView absBiddingBuyOutView = this.a;
        object = (View)object;
        return AbsBiddingBuyOutView.a(absBiddingBuyOutView, (View)object);
    }
}

