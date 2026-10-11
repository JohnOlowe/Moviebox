/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view.cardpage;

import android.animation.ValueAnimator;
import androidx.appcompat.widget.AppCompatImageView;
import com.transsion.wrapperad.view.cardpage.NativeCardPageAdHelper;

public final class d
implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ AppCompatImageView a;

    public /* synthetic */ d(AppCompatImageView appCompatImageView) {
        this.a = appCompatImageView;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        NativeCardPageAdHelper.b(this.a, valueAnimator);
    }
}

