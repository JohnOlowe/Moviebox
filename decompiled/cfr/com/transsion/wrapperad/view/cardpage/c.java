/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view.cardpage;

import android.animation.ValueAnimator;
import androidx.appcompat.widget.AppCompatImageView;
import com.transsion.wrapperad.view.cardpage.NativeCardPageAdHelper;

public final class c
implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ AppCompatImageView a;

    public /* synthetic */ c(AppCompatImageView appCompatImageView) {
        this.a = appCompatImageView;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        NativeCardPageAdHelper.a(this.a, valueAnimator);
    }
}

