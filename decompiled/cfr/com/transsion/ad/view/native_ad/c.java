/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.view.native_ad;

import android.view.View;
import com.transsion.ad.view.native_ad.BiddingFloatingIrregularAnimationView;
import kotlin.jvm.functions.Function1;

public final class c
implements Function1 {
    public final /* synthetic */ BiddingFloatingIrregularAnimationView a;

    public /* synthetic */ c(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView) {
        this.a = biddingFloatingIrregularAnimationView;
    }

    public final Object invoke(Object object) {
        BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView = this.a;
        object = (View)object;
        return BiddingFloatingIrregularAnimationView.k(biddingFloatingIrregularAnimationView, (View)object);
    }
}

