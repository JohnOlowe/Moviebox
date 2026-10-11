package com.transsion.audio.adapter;

import android.view.View;
import android.widget.ImageView;
import com.transsion.moviedetailapi.DownloadItem;

/* compiled from: source */
public final /* synthetic */ class e implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadItem f52128a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ImageView f52129b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SubjectListAdapter f52130c;

    public /* synthetic */ e(DownloadItem downloadItem, ImageView imageView, SubjectListAdapter subjectListAdapter) {
        this.f52128a = downloadItem;
        this.f52129b = imageView;
        this.f52130c = subjectListAdapter;
    }

    public final void onClick(View view) {
        SubjectListAdapter$refresh$1.d(this.f52128a, this.f52129b, this.f52130c, view);
    }
}
