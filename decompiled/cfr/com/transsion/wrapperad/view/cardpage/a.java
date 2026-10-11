/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view.cardpage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
import com.transsion.wrapperad.view.cardpage.NativeCardPageAdHelper;

public final class a
implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ FrameLayout a;

    public /* synthetic */ a(FrameLayout frameLayout) {
        this.a = frameLayout;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        NativeCardPageAdHelper.d(this.a, valueAnimator);
    }
}

