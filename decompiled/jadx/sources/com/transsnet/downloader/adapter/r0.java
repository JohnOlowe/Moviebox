package com.transsnet.downloader.adapter;

import android.view.View;
import com.transsion.baselib.db.download.DownloadBean;
import n6.a;

/* compiled from: source */
public final /* synthetic */ class r0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f70628a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DownloadBean f70629b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DownloadingHolder f70630c;

    public /* synthetic */ r0(a aVar, DownloadBean downloadBean, DownloadingHolder downloadingHolder) {
        this.f70628a = aVar;
        this.f70629b = downloadBean;
        this.f70630c = downloadingHolder;
    }

    public final void onClick(View view) {
        DownloadingHolder.D(this.f70628a, this.f70629b, this.f70630c, view);
    }
}
