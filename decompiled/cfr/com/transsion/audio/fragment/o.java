/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.fragment;

import android.view.View;
import com.transsion.audio.fragment.SubjectListFragment;
import com.transsnet.downloader.bean.DownloadListBean;

public final class o
implements View.OnClickListener {
    public final /* synthetic */ SubjectListFragment a;
    public final /* synthetic */ DownloadListBean b;

    public /* synthetic */ o(SubjectListFragment subjectListFragment, DownloadListBean downloadListBean) {
        this.a = subjectListFragment;
        this.b = downloadListBean;
    }

    public final void onClick(View view) {
        SubjectListFragment subjectListFragment = this.a;
        DownloadListBean downloadListBean = this.b;
        SubjectListFragment.c0(subjectListFragment, downloadListBean, view);
    }
}

