/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.preview;

import android.view.animation.Animation;
import com.transsion.ninegridview.preview.GifImagePreviewActivity;
import kotlin.jvm.internal.Intrinsics;

public final class GifImagePreviewActivity$e
implements Animation.AnimationListener {
    final /* synthetic */ GifImagePreviewActivity a;

    GifImagePreviewActivity$e(GifImagePreviewActivity gifImagePreviewActivity) {
        this.a = gifImagePreviewActivity;
    }

    public void onAnimationEnd(Animation animation) {
        Intrinsics.h(animation, "animation");
        this.a.finish();
    }

    public void onAnimationRepeat(Animation animation) {
        Intrinsics.h(animation, "animation");
    }

    public void onAnimationStart(Animation animation) {
        Intrinsics.h(animation, "animation");
    }
}

