package com.transsion.room.helper;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import com.transsion.room.R$layout;
import dk.a;
import hj.i;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class n {

    /* renamed from: a  reason: collision with root package name */
    public static final n f60490a = new n();

    private n() {
    }

    private final ObjectAnimator b(View view) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "translationY", new float[]{0.0f, -((float) a.b(12))});
        ofFloat.setDuration(500);
        ofFloat.setRepeatMode(2);
        ofFloat.setRepeatCount(-1);
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        Intrinsics.g(ofFloat, "apply(...)");
        return ofFloat;
    }

    /* access modifiers changed from: private */
    public static final void d(ObjectAnimator objectAnimator, FrameLayout frameLayout, View view) {
        try {
            Result.Companion companion = Result.Companion;
            objectAnimator.cancel();
            frameLayout.removeView(view);
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    public final void c(Activity activity) {
        Intrinsics.h(activity, "activity");
        FrameLayout frameLayout = (FrameLayout) activity.findViewById(16908290);
        View inflate = LayoutInflater.from(activity).inflate(R$layout.layout_room_tab_refresh, (ViewGroup) null);
        Intrinsics.e(inflate);
        ObjectAnimator b11 = b(inflate);
        b11.start();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = a.b(80);
        frameLayout.addView(inflate, layoutParams);
        i.f61672a.D("room_home", MapsKt.m(TuplesKt.a("opt_type", "refresh_float")));
        frameLayout.postDelayed(new m(b11, frameLayout, inflate), 3000);
    }
}
