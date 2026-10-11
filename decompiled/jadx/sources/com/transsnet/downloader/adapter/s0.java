package com.transsnet.downloader.adapter;

import android.view.View;
import com.transsion.baselib.db.download.DownloadBean;
import n6.a;

/* compiled from: source */
public final /* synthetic */ class s0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f70631a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DownloadBean f70632b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DownloadingHolder f70633c;

    public /* synthetic */ s0(a aVar, DownloadBean downloadBean, DownloadingHolder downloadingHolder) {
        this.f70631a = aVar;
        this.f70632b = downloadBean;
        this.f70633c = downloadingHolder;
    }

    public final void onClick(View view) {
        DownloadingHolder.E(this.f70631a, this.f70632b, this.f70633c, view);
    }
}
