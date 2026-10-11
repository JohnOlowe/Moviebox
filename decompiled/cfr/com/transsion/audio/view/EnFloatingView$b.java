/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.view;

import android.view.animation.Animation;
import com.transsion.audio.view.EnFloatingView;

class EnFloatingView$b
implements Animation.AnimationListener {
    final /* synthetic */ EnFloatingView a;

    EnFloatingView$b(EnFloatingView enFloatingView) {
        this.a = enFloatingView;
    }

    public void onAnimationEnd(Animation object) {
        EnFloatingView.l((EnFloatingView)this.a).c.setVisibility(8);
        object = this.a;
        Boolean bl = Boolean.FALSE;
        EnFloatingView.m((EnFloatingView)object, bl);
    }

    public void onAnimationRepeat(Animation animation) {
    }

    public void onAnimationStart(Animation object) {
        object = this.a;
        Boolean bl = Boolean.TRUE;
        EnFloatingView.m((EnFloatingView)object, bl);
    }
}

