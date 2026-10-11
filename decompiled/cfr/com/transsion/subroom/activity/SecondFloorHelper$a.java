/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.transsion.subroom.activity.SecondFloorHelper;
import kotlin.jvm.internal.Intrinsics;

public final class SecondFloorHelper$a
extends AnimatorListenerAdapter {
    final /* synthetic */ SecondFloorHelper a;
    final /* synthetic */ boolean b;
    final /* synthetic */ boolean c;
    final /* synthetic */ boolean d;
    final /* synthetic */ boolean e;
    final /* synthetic */ boolean f;

    SecondFloorHelper$a(SecondFloorHelper secondFloorHelper, boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5) {
        this.a = secondFloorHelper;
        this.b = bl;
        this.c = bl2;
        this.d = bl3;
        this.e = bl4;
        this.f = bl5;
    }

    public void onAnimationCancel(Animator animator2) {
        Intrinsics.h(animator2, "animation");
        super.onAnimationCancel(animator2);
        SecondFloorHelper.u(this.a, false);
        SecondFloorHelper secondFloorHelper = this.a;
        boolean bl = this.b;
        boolean bl2 = this.c;
        boolean bl3 = this.d;
        boolean bl4 = this.e;
        boolean bl5 = this.f;
        SecondFloorHelper.r(secondFloorHelper, bl, bl2, bl3, bl4, bl5);
    }

    public void onAnimationEnd(Animator animator2) {
        Intrinsics.h(animator2, "animation");
        super.onAnimationEnd(animator2);
        SecondFloorHelper.u(this.a, false);
        SecondFloorHelper secondFloorHelper = this.a;
        boolean bl = this.b;
        boolean bl2 = this.c;
        boolean bl3 = this.d;
        boolean bl4 = this.e;
        boolean bl5 = this.f;
        SecondFloorHelper.r(secondFloorHelper, bl, bl2, bl3, bl4, bl5);
    }
}

