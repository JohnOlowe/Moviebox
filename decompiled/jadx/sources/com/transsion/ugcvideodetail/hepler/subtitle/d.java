package com.transsion.ugcvideodetail.hepler.subtitle;

import com.transsion.subtitle_download.db.SubtitleDownloadTable;

/* compiled from: source */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SubtitleDownloadTable f68529a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ UGCImmVideoSubtitleControlImp f68530b;

    public /* synthetic */ d(SubtitleDownloadTable subtitleDownloadTable, UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp) {
        this.f68529a = subtitleDownloadTable;
        this.f68530b = uGCImmVideoSubtitleControlImp;
    }

    public final void run() {
        UGCImmVideoSubtitleControlImp$downloadListener$1.b(this.f68529a, this.f68530b);
    }
}
