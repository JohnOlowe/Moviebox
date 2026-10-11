/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.preview;

import android.view.View;
import android.view.animation.Animation;
import com.transsion.ninegridview.preview.GifImagePreviewActivity;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import on.a;

public final class GifImagePreviewActivity$h
implements Animation.AnimationListener {
    final /* synthetic */ GifImagePreviewActivity a;

    GifImagePreviewActivity$h(GifImagePreviewActivity gifImagePreviewActivity) {
        this.a = gifImagePreviewActivity;
    }

    public void onAnimationEnd(Animation object) {
        Intrinsics.h(object, "animation");
        object = ((a)this.a.getMViewBinding()).d;
        Intrinsics.g(object, "rootView");
        c.k((View)object);
    }

    public void onAnimationRepeat(Animation animation) {
        Intrinsics.h(animation, "animation");
    }

    public void onAnimationStart(Animation animation) {
        Intrinsics.h(animation, "animation");
    }
}

