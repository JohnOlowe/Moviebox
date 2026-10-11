package com.transsnet.downloader.adapter;

import android.view.View;
import com.transsion.baselib.db.download.DownloadBean;
import n6.a;

/* compiled from: source */
public final /* synthetic */ class p0 implements View.OnLongClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f70619a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DownloadBean f70620b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DownloadingHolder f70621c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f70622d;

    public /* synthetic */ p0(a aVar, DownloadBean downloadBean, DownloadingHolder downloadingHolder, int i11) {
        this.f70619a = aVar;
        this.f70620b = downloadBean;
        this.f70621c = downloadingHolder;
        this.f70622d = i11;
    }

    public final boolean onLongClick(View view) {
        return DownloadingHolder.B(this.f70619a, this.f70620b, this.f70621c, this.f70622d, view);
    }
}
