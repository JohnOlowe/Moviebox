/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget.shimmer;

import android.animation.ValueAnimator;
import com.transsion.shorttv_pugc.base.widget.shimmer.b;

class b$a
implements ValueAnimator.AnimatorUpdateListener {
    final /* synthetic */ b a;

    b$a(b b9) {
        this.a = b9;
    }

    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.a.invalidateSelf();
    }
}

