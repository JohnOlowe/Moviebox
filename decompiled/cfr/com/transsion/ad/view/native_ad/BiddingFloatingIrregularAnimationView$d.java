/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.view.native_ad;

import android.view.animation.Animation;
import com.transsion.ad.view.native_ad.BiddingFloatingIrregularAnimationView;

public final class BiddingFloatingIrregularAnimationView$d
implements Animation.AnimationListener {
    final /* synthetic */ BiddingFloatingIrregularAnimationView a;

    BiddingFloatingIrregularAnimationView$d(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView) {
        this.a = biddingFloatingIrregularAnimationView;
    }

    public void onAnimationEnd(Animation animation) {
        BiddingFloatingIrregularAnimationView.access$setCurrentTranslationX$p(this.a, 0.0f);
    }

    public void onAnimationRepeat(Animation animation) {
    }

    public void onAnimationStart(Animation animation) {
    }
}

