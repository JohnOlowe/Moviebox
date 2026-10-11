/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.preview;

import android.animation.Animator;
import android.view.View;
import com.transsion.ninegridview.preview.ImagePreviewActivity;
import kotlin.jvm.internal.Intrinsics;

public final class ImagePreviewActivity$b
implements Animator.AnimatorListener {
    final /* synthetic */ ImagePreviewActivity a;

    ImagePreviewActivity$b(ImagePreviewActivity imagePreviewActivity) {
        this.a = imagePreviewActivity;
    }

    public void onAnimationCancel(Animator animator2) {
        Intrinsics.h(animator2, "animation");
    }

    public void onAnimationEnd(Animator animator2) {
        Intrinsics.h(animator2, "animation");
    }

    public void onAnimationRepeat(Animator animator2) {
        Intrinsics.h(animator2, "animation");
    }

    public void onAnimationStart(Animator object) {
        String string2 = "animation";
        Intrinsics.h(object, string2);
        object = ImagePreviewActivity.access$getRootView$p(this.a);
        if (object == null) {
            Intrinsics.z("rootView");
            object = null;
        }
        ((View)object).setBackgroundColor(0);
    }
}

