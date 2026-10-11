/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.view;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import com.transsion.audio.view.EnFloatingView;

class EnFloatingView$e
implements Animation.AnimationListener {
    final /* synthetic */ EnFloatingView a;

    EnFloatingView$e(EnFloatingView enFloatingView) {
        this.a = enFloatingView;
    }

    public void onAnimationEnd(Animation object) {
        EnFloatingView.l((EnFloatingView)this.a).b.setVisibility(8);
        object = this.a;
        Object object2 = EnFloatingView.n((EnFloatingView)object, false);
        ((View)object).setLayoutParams((ViewGroup.LayoutParams)object2);
        object = this.a;
        object2 = Boolean.FALSE;
        EnFloatingView.m((EnFloatingView)object, (Boolean)object2);
    }

    public void onAnimationRepeat(Animation animation) {
    }

    public void onAnimationStart(Animation object) {
        object = this.a;
        Boolean bl = Boolean.TRUE;
        EnFloatingView.m((EnFloatingView)object, bl);
    }
}

