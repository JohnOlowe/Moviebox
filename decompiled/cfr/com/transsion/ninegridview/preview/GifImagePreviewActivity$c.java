/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.preview;

import android.animation.Animator;
import com.transsion.ninegridview.preview.GifImagePreviewActivity;
import kotlin.jvm.internal.Intrinsics;
import on.a;

public final class GifImagePreviewActivity$c
implements Animator.AnimatorListener {
    final /* synthetic */ GifImagePreviewActivity a;

    GifImagePreviewActivity$c(GifImagePreviewActivity gifImagePreviewActivity) {
        this.a = gifImagePreviewActivity;
    }

    public void onAnimationCancel(Animator animator2) {
        Intrinsics.h(animator2, "animation");
    }

    public void onAnimationEnd(Animator animator2) {
        Intrinsics.h(animator2, "animation");
        this.a.finish();
        this.a.overridePendingTransition(0, 0);
    }

    public void onAnimationRepeat(Animator animator2) {
        Intrinsics.h(animator2, "animation");
    }

    public void onAnimationStart(Animator animator2) {
        Intrinsics.h(animator2, "animation");
        ((a)this.a.getMViewBinding()).d.setBackgroundColor(0);
    }
}

