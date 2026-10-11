package com.transsnet.downloader.adapter;

import android.content.Context;
import android.view.View;

/* compiled from: source */
public final /* synthetic */ class x implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadedHolder f70640a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f70641b;

    public /* synthetic */ x(DownloadedHolder downloadedHolder, Context context) {
        this.f70640a = downloadedHolder;
        this.f70641b = context;
    }

    public final void onClick(View view) {
        DownloadedHolder.V(this.f70640a, this.f70641b, view);
    }
}
