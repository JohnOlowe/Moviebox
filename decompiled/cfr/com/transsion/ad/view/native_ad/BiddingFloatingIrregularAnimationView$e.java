/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.view.native_ad;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$r;
import com.transsion.ad.view.native_ad.BiddingFloatingIrregularAnimationView;
import kotlin.jvm.internal.Intrinsics;

public final class BiddingFloatingIrregularAnimationView$e
extends RecyclerView$r {
    final /* synthetic */ BiddingFloatingIrregularAnimationView a;

    BiddingFloatingIrregularAnimationView$e(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView) {
        this.a = biddingFloatingIrregularAnimationView;
    }

    public void onScrollStateChanged(RecyclerView viewGroup, int n8) {
        String string2 = "recyclerView";
        Intrinsics.h(viewGroup, string2);
        super.onScrollStateChanged((RecyclerView)viewGroup, n8);
        if (n8 != 0) {
            int n9 = 1;
            if (n8 == n9) {
                BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView = this.a;
                biddingFloatingIrregularAnimationView.changeState(n9 != 0);
            }
        } else {
            viewGroup = this.a;
            n8 = 0;
            Object var5_6 = null;
            ((BiddingFloatingIrregularAnimationView)viewGroup).changeState(false);
        }
    }
}

