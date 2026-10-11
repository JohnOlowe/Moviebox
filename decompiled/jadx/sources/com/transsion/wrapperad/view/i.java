package com.transsion.wrapperad.view;

import android.view.View;
import android.widget.ImageView;

/* compiled from: source */
public final /* synthetic */ class i implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadMovieAdView f70465a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ImageView f70466b;

    public /* synthetic */ i(DownloadMovieAdView downloadMovieAdView, ImageView imageView) {
        this.f70465a = downloadMovieAdView;
        this.f70466b = imageView;
    }

    public final void onClick(View view) {
        DownloadMovieAdView.b(this.f70465a, this.f70466b, view);
    }
}
