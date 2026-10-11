package com.transsnet.downloader.adapter;

import android.view.View;
import n6.a;

/* compiled from: source */
public final /* synthetic */ class d0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadedHolder f70585a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f70586b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ a f70587c;

    public /* synthetic */ d0(DownloadedHolder downloadedHolder, int i11, a aVar) {
        this.f70585a = downloadedHolder;
        this.f70586b = i11;
        this.f70587c = aVar;
    }

    public final void onClick(View view) {
        DownloadedHolder.G(this.f70585a, this.f70586b, this.f70587c, view);
    }
}
