package com.transsnet.downloader.util;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* compiled from: source */
public final /* synthetic */ class s implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImageView f71927a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Bitmap f71928b;

    public /* synthetic */ s(ImageView imageView, Bitmap bitmap) {
        this.f71927a = imageView;
        this.f71928b = bitmap;
    }

    public final void run() {
        DownloadUtilKt$loadImageWithBuiltIn$1.g(this.f71927a, this.f71928b);
    }
}
