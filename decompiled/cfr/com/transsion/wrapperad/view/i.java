/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view;

import android.view.View;
import android.widget.ImageView;
import com.transsion.wrapperad.view.DownloadMovieAdView;

public final class i
implements View.OnClickListener {
    public final /* synthetic */ DownloadMovieAdView a;
    public final /* synthetic */ ImageView b;

    public /* synthetic */ i(DownloadMovieAdView downloadMovieAdView, ImageView imageView) {
        this.a = downloadMovieAdView;
        this.b = imageView;
    }

    public final void onClick(View view) {
        DownloadMovieAdView downloadMovieAdView = this.a;
        ImageView imageView = this.b;
        DownloadMovieAdView.a(downloadMovieAdView, imageView, view);
    }
}

