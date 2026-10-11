package com.transsnet.downloader.adapter;

import android.view.View;
import n6.a;

/* compiled from: source */
public final /* synthetic */ class f0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f70594a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DownloadedHolder f70595b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f70596c;

    public /* synthetic */ f0(a aVar, DownloadedHolder downloadedHolder, int i11) {
        this.f70594a = aVar;
        this.f70595b = downloadedHolder;
        this.f70596c = i11;
    }

    public final void onClick(View view) {
        DownloadedHolder.I(this.f70594a, this.f70595b, this.f70596c, view);
    }
}
