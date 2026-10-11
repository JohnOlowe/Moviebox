/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.adapter;

import android.view.View;
import android.widget.ImageView;
import com.transsion.audio.adapter.SubjectListAdapter;
import com.transsion.audio.adapter.SubjectListAdapter$refresh$1;
import com.transsion.moviedetailapi.DownloadItem;

public final class e
implements View.OnClickListener {
    public final /* synthetic */ DownloadItem a;
    public final /* synthetic */ ImageView b;
    public final /* synthetic */ SubjectListAdapter c;

    public /* synthetic */ e(DownloadItem downloadItem, ImageView imageView, SubjectListAdapter subjectListAdapter) {
        this.a = downloadItem;
        this.b = imageView;
        this.c = subjectListAdapter;
    }

    public final void onClick(View view) {
        DownloadItem downloadItem = this.a;
        ImageView imageView = this.b;
        SubjectListAdapter subjectListAdapter = this.c;
        SubjectListAdapter$refresh$1.a(downloadItem, imageView, subjectListAdapter, view);
    }
}

