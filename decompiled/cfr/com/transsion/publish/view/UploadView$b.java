/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.view;

import android.view.animation.Animation;
import com.transsion.publish.view.UploadView;

public final class UploadView$b
implements Animation.AnimationListener {
    final /* synthetic */ UploadView a;

    UploadView$b(UploadView uploadView) {
        this.a = uploadView;
    }

    public void onAnimationEnd(Animation animation) {
        UploadView.access$setLastSucceedTime$p(this.a, 0L);
        this.a.clearAnimation();
        this.a.dismiss();
    }

    public void onAnimationRepeat(Animation animation) {
    }

    public void onAnimationStart(Animation animation) {
    }
}

