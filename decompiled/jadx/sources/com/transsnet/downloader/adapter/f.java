package com.transsnet.downloader.adapter;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.transsion.baselib.db.download.DownloadBean;

/* compiled from: source */
public final /* synthetic */ class f implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g f70591a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppCompatImageView f70592b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DownloadBean f70593c;

    public /* synthetic */ f(g gVar, AppCompatImageView appCompatImageView, DownloadBean downloadBean) {
        this.f70591a = gVar;
        this.f70592b = appCompatImageView;
        this.f70593c = downloadBean;
    }

    public final void onClick(View view) {
        g.E1(this.f70591a, this.f70592b, this.f70593c, view);
    }
}
