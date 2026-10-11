/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.preview;

import android.view.animation.Animation;
import com.transsion.ninegridview.preview.ImagePreviewActivity;
import kotlin.jvm.internal.Intrinsics;

public final class ImagePreviewActivity$c
implements Animation.AnimationListener {
    final /* synthetic */ ImagePreviewActivity a;

    ImagePreviewActivity$c(ImagePreviewActivity imagePreviewActivity) {
        this.a = imagePreviewActivity;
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

