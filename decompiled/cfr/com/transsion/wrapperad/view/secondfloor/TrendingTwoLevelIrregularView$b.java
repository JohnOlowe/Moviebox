/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view.secondfloor;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class TrendingTwoLevelIrregularView$b
extends AnimatorListenerAdapter {
    final /* synthetic */ Function0 a;

    TrendingTwoLevelIrregularView$b(Function0 function0) {
        this.a = function0;
    }

    public void onAnimationEnd(Animator object) {
        String string2 = "animation";
        Intrinsics.h(object, string2);
        super.onAnimationEnd((Animator)object);
        object = this.a;
        if (object != null) {
            object.invoke();
        }
    }
}

