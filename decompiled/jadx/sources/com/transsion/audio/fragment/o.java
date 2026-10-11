package com.transsion.audio.fragment;

import android.view.View;
import com.transsnet.downloader.bean.DownloadListBean;

/* compiled from: source */
public final /* synthetic */ class o implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SubjectListFragment f52188a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DownloadListBean f52189b;

    public /* synthetic */ o(SubjectListFragment subjectListFragment, DownloadListBean downloadListBean) {
        this.f52188a = subjectListFragment;
        this.f52189b = downloadListBean;
    }

    public final void onClick(View view) {
        SubjectListFragment.J0(this.f52188a, this.f52189b, view);
    }
}
