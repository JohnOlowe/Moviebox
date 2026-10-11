/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view.cardpage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import com.transsion.wrapperad.view.cardpage.NativeCardPageAdHelper;
import com.transsion.wrapperad.view.cardpage.f;
import kotlin.jvm.internal.Intrinsics;

public final class NativeCardPageAdHelper$b
extends AnimatorListenerAdapter {
    final /* synthetic */ ObjectAnimator a;
    final /* synthetic */ NativeCardPageAdHelper b;
    final /* synthetic */ f c;

    NativeCardPageAdHelper$b(ObjectAnimator objectAnimator, NativeCardPageAdHelper nativeCardPageAdHelper, f f9) {
        this.a = objectAnimator;
        this.b = nativeCardPageAdHelper;
        this.c = f9;
    }

    public void onAnimationEnd(Animator object) {
        Intrinsics.h(object, "animation");
        super.onAnimationEnd((Animator)object);
        this.a.removeAllListeners();
        object = this.b;
        f f9 = this.c;
        NativeCardPageAdHelper.o((NativeCardPageAdHelper)object, f9);
    }
}

