/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.view.native_ad;

import android.view.animation.Animation;
import com.transsion.ad.view.native_ad.BiddingFloatingIrregularAnimationView;

public final class BiddingFloatingIrregularAnimationView$c
implements Animation.AnimationListener {
    final /* synthetic */ BiddingFloatingIrregularAnimationView a;
    final /* synthetic */ float b;

    BiddingFloatingIrregularAnimationView$c(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView, float f9) {
        this.a = biddingFloatingIrregularAnimationView;
        this.b = f9;
    }

    public void onAnimationEnd(Animation object) {
        object = this.a;
        float f9 = this.b;
        BiddingFloatingIrregularAnimationView.access$setCurrentTranslationX$p((BiddingFloatingIrregularAnimationView)object, f9);
    }

    public void onAnimationRepeat(Animation animation) {
    }

    public void onAnimationStart(Animation animation) {
    }
}

