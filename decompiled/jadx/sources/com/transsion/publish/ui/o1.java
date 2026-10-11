package com.transsion.publish.ui;

import android.graphics.Bitmap;

/* compiled from: source */
public final /* synthetic */ class o1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoPreviewActivity f59485a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Bitmap f59486b;

    public /* synthetic */ o1(VideoPreviewActivity videoPreviewActivity, Bitmap bitmap) {
        this.f59485a = videoPreviewActivity;
        this.f59486b = bitmap;
    }

    public final void run() {
        VideoPreviewActivity.x0(this.f59485a, this.f59486b);
    }
}
