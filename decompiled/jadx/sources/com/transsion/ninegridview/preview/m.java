package com.transsion.ninegridview.preview;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.ImageView;
import com.transsion.ninegridview.ImageInfo;

/* compiled from: source */
public final /* synthetic */ class m implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f56614a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ImagePreviewActivity f56615b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ImageInfo f56616c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ImageView f56617d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ float f56618e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ float f56619f;

    public /* synthetic */ m(View view, ImagePreviewActivity imagePreviewActivity, ImageInfo imageInfo, ImageView imageView, float f11, float f12) {
        this.f56614a = view;
        this.f56615b = imagePreviewActivity;
        this.f56616c = imageInfo;
        this.f56617d = imageView;
        this.f56618e = f11;
        this.f56619f = f12;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ImagePreviewActivity.onPreDraw$lambda$6(this.f56614a, this.f56615b, this.f56616c, this.f56617d, this.f56618e, this.f56619f, valueAnimator);
    }
}
