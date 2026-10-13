package com.transsion.subroom.activity;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;

/* compiled from: source */
public final class SecondFloorHelper$startGuideAnimation$1$1 extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ SecondFloorHelper a;

    SecondFloorHelper$startGuideAnimation$1$1(SecondFloorHelper secondFloorHelper) {
        this.a = secondFloorHelper;
    }

    public void onAnimationEnd(Animator animator) {
        Intrinsics.h(animator, "animation");
        super.onAnimationEnd(animator);
        this.a.h = null;
        SecondFloorHelper secondFloorHelper = this.a;
        secondFloorHelper.m = kotlinx.coroutines.i.d(secondFloorHelper.l, (CoroutineContext) null, (CoroutineStart) null, new SecondFloorHelper$startGuideAnimation$1$1$onAnimationEnd$1(this.a, (Continuation) null), 3, (Object) null);
    }
}
