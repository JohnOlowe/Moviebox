package com.transsnet.downloader.adapter;

import android.view.View;
import n6.a;

/* compiled from: source */
public final /* synthetic */ class e0 implements View.OnLongClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadedHolder f70588a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f70589b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ a f70590c;

    public /* synthetic */ e0(DownloadedHolder downloadedHolder, int i11, a aVar) {
        this.f70588a = downloadedHolder;
        this.f70589b = i11;
        this.f70590c = aVar;
    }

    public final boolean onLongClick(View view) {
        return DownloadedHolder.H(this.f70588a, this.f70589b, this.f70590c, view);
    }
}
