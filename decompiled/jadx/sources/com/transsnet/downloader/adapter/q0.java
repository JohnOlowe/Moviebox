package com.transsnet.downloader.adapter;

import android.view.View;
import com.transsion.baselib.db.download.DownloadBean;
import n6.a;

/* compiled from: source */
public final /* synthetic */ class q0 implements View.OnLongClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f70624a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DownloadBean f70625b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DownloadingHolder f70626c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f70627d;

    public /* synthetic */ q0(a aVar, DownloadBean downloadBean, DownloadingHolder downloadingHolder, int i11) {
        this.f70624a = aVar;
        this.f70625b = downloadBean;
        this.f70626c = downloadingHolder;
        this.f70627d = i11;
    }

    public final boolean onLongClick(View view) {
        return DownloadingHolder.C(this.f70624a, this.f70625b, this.f70626c, this.f70627d, view);
    }
}
