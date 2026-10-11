package com.transsnet.downloader.fragment;

import android.view.View;

/* compiled from: source */
public final /* synthetic */ class u5 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadingListFragment f71400a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f71401b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f71402c;

    public /* synthetic */ u5(DownloadingListFragment downloadingListFragment, boolean z10, boolean z11) {
        this.f71400a = downloadingListFragment;
        this.f71401b = z10;
        this.f71402c = z11;
    }

    public final void onClick(View view) {
        DownloadingListFragment.c1(this.f71400a, this.f71401b, this.f71402c, view);
    }
}
