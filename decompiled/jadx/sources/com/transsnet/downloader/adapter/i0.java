package com.transsnet.downloader.adapter;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* compiled from: source */
public final /* synthetic */ class i0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImageView f70597a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Bitmap f70598b;

    public /* synthetic */ i0(ImageView imageView, Bitmap bitmap) {
        this.f70597a = imageView;
        this.f70598b = bitmap;
    }

    public final void run() {
        DownloadedHolderKt$loadImageWithBuiltIn$1.g(this.f70597a, this.f70598b);
    }
}
