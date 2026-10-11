/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.transsion.subroom.activity.SecondFloorHelper;
import com.transsion.subroom.activity.SecondFloorHelper$startGuideAnimation$1$1$onAnimationEnd$1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;

public final class SecondFloorHelper$startGuideAnimation$1$1
extends AnimatorListenerAdapter {
    final /* synthetic */ SecondFloorHelper a;

    SecondFloorHelper$startGuideAnimation$1$1(SecondFloorHelper secondFloorHelper) {
        this.a = secondFloorHelper;
    }

    public void onAnimationEnd(Animator object) {
        Intrinsics.h(object, "animation");
        super.onAnimationEnd((Animator)object);
        SecondFloorHelper.v(this.a, null);
        object = this.a;
        n0 n02 = SecondFloorHelper.p((SecondFloorHelper)object);
        SecondFloorHelper secondFloorHelper = this.a;
        SecondFloorHelper$startGuideAnimation$1$1$onAnimationEnd$1 secondFloorHelper$startGuideAnimation$1$1$onAnimationEnd$1 = new SecondFloorHelper$startGuideAnimation$1$1$onAnimationEnd$1(secondFloorHelper, null);
        t1 t12 = i.d(n02, null, null, secondFloorHelper$startGuideAnimation$1$1$onAnimationEnd$1, 3, null);
        SecondFloorHelper.w((SecondFloorHelper)object, t12);
    }
}

