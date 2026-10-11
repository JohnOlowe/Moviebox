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
    final /* synthetic */ SecondFloorHelper f66787a;

    SecondFloorHelper$startGuideAnimation$1$1(SecondFloorHelper secondFloorHelper) {
        this.f66787a = secondFloorHelper;
    }

    public void onAnimationEnd(Animator animator) {
        Intrinsics.h(animator, "animation");
        super.onAnimationEnd(animator);
        this.f66787a.f66762h = null;
        SecondFloorHelper secondFloorHelper = this.f66787a;
        secondFloorHelper.f66767m = k.d(secondFloorHelper.f66766l, (CoroutineContext) null, (CoroutineStart) null, new SecondFloorHelper$startGuideAnimation$1$1$onAnimationEnd$1(this.f66787a, (Continuation<? super SecondFloorHelper$startGuideAnimation$1$1$onAnimationEnd$1>) null), 3, (Object) null);
    }
}
