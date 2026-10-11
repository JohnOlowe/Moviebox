/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.view;

import android.view.animation.Animation;
import com.transsion.audio.view.EnFloatingView;

class EnFloatingView$d
implements Animation.AnimationListener {
    final /* synthetic */ EnFloatingView a;

    EnFloatingView$d(EnFloatingView enFloatingView) {
        this.a = enFloatingView;
    }

    public void onAnimationEnd(Animation animation) {
    }

    public void onAnimationRepeat(Animation animation) {
    }

    public void onAnimationStart(Animation animation) {
        EnFloatingView.l((EnFloatingView)this.a).c.setVisibility(0);
    }
}

