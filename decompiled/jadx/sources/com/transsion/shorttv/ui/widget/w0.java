package com.transsion.shorttv.ui.widget;

import com.transsion.subtitle_download.db.SubtitleDownloadTable;

/* compiled from: source */
public final /* synthetic */ class w0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ShortTvVideoItemView f65838a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SubtitleDownloadTable f65839b;

    public /* synthetic */ w0(ShortTvVideoItemView shortTvVideoItemView, SubtitleDownloadTable subtitleDownloadTable) {
        this.f65838a = shortTvVideoItemView;
        this.f65839b = subtitleDownloadTable;
    }

    public final void run() {
        ShortTvVideoItemView.u0(this.f65838a, this.f65839b);
    }
}
