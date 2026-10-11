/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.view;

import android.view.View;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import com.transsion.audio.view.EnFloatingView;

class EnFloatingView$c
implements Animation.AnimationListener {
    final /* synthetic */ EnFloatingView a;

    EnFloatingView$c(EnFloatingView enFloatingView) {
        this.a = enFloatingView;
    }

    public void onAnimationEnd(Animation animation) {
    }

    public void onAnimationRepeat(Animation animation) {
    }

    public void onAnimationStart(Animation object) {
        EnFloatingView.l((EnFloatingView)this.a).b.setVisibility(0);
        object = this.a;
        FrameLayout.LayoutParams layoutParams = EnFloatingView.n((EnFloatingView)object, true);
        ((View)object).setLayoutParams(layoutParams);
    }
}

