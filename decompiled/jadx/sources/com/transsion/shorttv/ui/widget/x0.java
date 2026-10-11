package com.transsion.shorttv.ui.widget;

import com.transsion.subtitle_download.db.SubtitleDownloadTable;

/* compiled from: source */
public final /* synthetic */ class x0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ShortTvVideoItemView f65843a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SubtitleDownloadTable f65844b;

    public /* synthetic */ x0(ShortTvVideoItemView shortTvVideoItemView, SubtitleDownloadTable subtitleDownloadTable) {
        this.f65843a = shortTvVideoItemView;
        this.f65844b = subtitleDownloadTable;
    }

    public final void run() {
        ShortTvVideoItemView.w0(this.f65843a, this.f65844b);
    }
}
