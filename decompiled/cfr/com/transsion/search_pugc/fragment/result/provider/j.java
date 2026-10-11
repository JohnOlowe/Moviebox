/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.result.provider;

import android.animation.ValueAnimator;
import android.view.View;
import com.transsion.search_pugc.fragment.result.provider.k;

public final class j
implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ View a;

    public /* synthetic */ j(View view) {
        this.a = view;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        k.B(this.a, valueAnimator);
    }
}

