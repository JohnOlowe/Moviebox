/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.helper;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import com.transsion.room.R$layout;
import com.transsion.room.helper.m;
import dk.a;
import hj.i;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

public final class n {
    public static final n a;

    static {
        n n8;
        a = n8 = new n();
    }

    private n() {
    }

    public static /* synthetic */ void a(ObjectAnimator objectAnimator, FrameLayout frameLayout, View view) {
        n.d(objectAnimator, frameLayout, view);
    }

    private final ObjectAnimator b(View object) {
        float f9 = -((float)dk.a.b(12));
        int n8 = 2;
        float[] fArray = new float[n8];
        fArray[0] = 0.0f;
        fArray[1] = f9;
        object = ObjectAnimator.ofFloat(object, "translationY", fArray);
        ((ObjectAnimator)object).setDuration(500L);
        ((ValueAnimator)object).setRepeatMode(n8);
        ((ValueAnimator)object).setRepeatCount(-1);
        AccelerateDecelerateInterpolator accelerateDecelerateInterpolator = new AccelerateDecelerateInterpolator();
        ((Animator)object).setInterpolator(accelerateDecelerateInterpolator);
        Intrinsics.g(object, "apply(...)");
        return object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final void d(ObjectAnimator object, FrameLayout object2, View view) {
        try {
            // empty try
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            Object object3 = ResultKt.a(throwable);
            Result.constructor-impl(object3);
            return;
        }
        {
            ((Animator)object).cancel();
            ((ViewGroup)object2).removeView(view);
            object = Unit.a;
            Result.constructor-impl(object);
            return;
        }
    }

    public final void c(Activity object) {
        Intrinsics.h(object, "activity");
        FrameLayout frameLayout = (FrameLayout)((Activity)object).findViewById(0x1020002);
        object = LayoutInflater.from((Context)object);
        int n8 = R$layout.layout_room_tab_refresh;
        object = ((LayoutInflater)object).inflate(n8, null);
        Intrinsics.e(object);
        ObjectAnimator objectAnimator = this.b((View)object);
        objectAnimator.start();
        int n9 = -2;
        Object object2 = new FrameLayout.LayoutParams(n9, n9);
        ((FrameLayout.LayoutParams)object2).gravity = 81;
        ((FrameLayout.LayoutParams)object2).bottomMargin = n9 = dk.a.b(80);
        frameLayout.addView((View)object, (ViewGroup.LayoutParams)object2);
        object2 = TuplesKt.a("opt_type", "refresh_float");
        Pair[] pairArray = new Pair[]{object2};
        object2 = MapsKt.m(pairArray);
        i.a.D("room_home", (Map)object2);
        object2 = new m(objectAnimator, frameLayout, (View)object);
        frameLayout.postDelayed((Runnable)object2, 3000L);
    }
}

