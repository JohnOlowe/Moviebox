/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.preview;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.ImageView;
import com.transsion.ninegridview.ImageInfo;
import com.transsion.ninegridview.preview.ImagePreviewActivity;

public final class m
implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ ImagePreviewActivity b;
    public final /* synthetic */ ImageInfo c;
    public final /* synthetic */ ImageView d;
    public final /* synthetic */ float e;
    public final /* synthetic */ float f;

    public /* synthetic */ m(View view, ImagePreviewActivity imagePreviewActivity, ImageInfo imageInfo, ImageView imageView, float f9, float f10) {
        this.a = view;
        this.b = imagePreviewActivity;
        this.c = imageInfo;
        this.d = imageView;
        this.e = f9;
        this.f = f10;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        View view = this.a;
        ImagePreviewActivity imagePreviewActivity = this.b;
        ImageInfo imageInfo = this.c;
        ImageView imageView = this.d;
        float f9 = this.e;
        float f10 = this.f;
        ImagePreviewActivity.i0(view, imagePreviewActivity, imageInfo, imageView, f9, f10, valueAnimator);
    }
}

