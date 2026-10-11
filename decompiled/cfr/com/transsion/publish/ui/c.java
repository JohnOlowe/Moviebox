/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import com.transsion.publish.ui.ClippingImageActivity;
import com.transsion.publish.view.clip.ClipImageView;
import io.reactivex.rxjava3.core.k;
import io.reactivex.rxjava3.core.l;

public final class c
implements l {
    public final /* synthetic */ ClippingImageActivity a;
    public final /* synthetic */ ClipImageView b;

    public /* synthetic */ c(ClippingImageActivity clippingImageActivity, ClipImageView clipImageView) {
        this.a = clippingImageActivity;
        this.b = clipImageView;
    }

    public final void a(k k8) {
        ClippingImageActivity clippingImageActivity = this.a;
        ClipImageView clipImageView = this.b;
        ClippingImageActivity.g0(clippingImageActivity, clipImageView, k8);
    }
}

