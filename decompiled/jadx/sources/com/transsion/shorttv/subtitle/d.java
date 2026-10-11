package com.transsion.shorttv.subtitle;

import com.transsion.subtitle_download.db.SubtitleDownloadTable;

/* compiled from: source */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SubtitleDownloadTable f65288a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ShortTVSubtitleControlImp f65289b;

    public /* synthetic */ d(SubtitleDownloadTable subtitleDownloadTable, ShortTVSubtitleControlImp shortTVSubtitleControlImp) {
        this.f65288a = subtitleDownloadTable;
        this.f65289b = shortTVSubtitleControlImp;
    }

    public final void run() {
        ShortTVSubtitleControlImp$downloadListener$1.b(this.f65288a, this.f65289b);
    }
}
