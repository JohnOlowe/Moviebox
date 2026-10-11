/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.ad;

import android.animation.ValueAnimator;
import com.transsion.rewardscenter.task.ad.StageTaskProgressLayout;

public final class f0
implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ StageTaskProgressLayout a;

    public /* synthetic */ f0(StageTaskProgressLayout stageTaskProgressLayout) {
        this.a = stageTaskProgressLayout;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        StageTaskProgressLayout.i(this.a, valueAnimator);
    }
}

