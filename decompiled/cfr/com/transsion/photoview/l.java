/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.photoview;

import android.animation.ValueAnimator;
import android.widget.ImageView;
import com.transsion.photoview.n;

public final class l
implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ n a;
    public final /* synthetic */ ImageView b;

    public /* synthetic */ l(n n8, ImageView imageView) {
        this.a = n8;
        this.b = imageView;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        n n8 = this.a;
        ImageView imageView = this.b;
        n.a(n8, imageView, valueAnimator);
    }
}

