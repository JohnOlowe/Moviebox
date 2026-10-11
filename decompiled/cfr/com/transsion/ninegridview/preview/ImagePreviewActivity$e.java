/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.preview;

import android.view.View;
import android.view.animation.Animation;
import com.transsion.ninegridview.preview.ImagePreviewActivity;
import kotlin.jvm.internal.Intrinsics;

public final class ImagePreviewActivity$e
implements Animation.AnimationListener {
    final /* synthetic */ ImagePreviewActivity a;

    ImagePreviewActivity$e(ImagePreviewActivity imagePreviewActivity) {
        this.a = imagePreviewActivity;
    }

    public void onAnimationEnd(Animation object) {
        String string2 = "animation";
        Intrinsics.h(object, string2);
        object = ImagePreviewActivity.access$getRootView$p(this.a);
        if (object == null) {
            Intrinsics.z("rootView");
            object = null;
        }
        ((View)object).setVisibility(0);
    }

    public void onAnimationRepeat(Animation animation) {
        Intrinsics.h(animation, "animation");
    }

    public void onAnimationStart(Animation animation) {
        Intrinsics.h(animation, "animation");
    }
}

