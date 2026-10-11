package com.transsnet.downloader.adapter;

import android.view.View;
import com.transsion.baselib.db.download.DownloadBean;
import n6.a;

/* compiled from: source */
public final /* synthetic */ class o0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f70614a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DownloadBean f70615b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DownloadingHolder f70616c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f70617d;

    public /* synthetic */ o0(a aVar, DownloadBean downloadBean, DownloadingHolder downloadingHolder, int i11) {
        this.f70614a = aVar;
        this.f70615b = downloadBean;
        this.f70616c = downloadingHolder;
        this.f70617d = i11;
    }

    public final void onClick(View view) {
        DownloadingHolder.A(this.f70614a, this.f70615b, this.f70616c, this.f70617d, view);
    }
}
