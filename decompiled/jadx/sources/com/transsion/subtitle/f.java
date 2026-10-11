package com.transsion.subtitle;

import com.transsion.subtitle_download.db.SubtitleDownloadTable;

/* compiled from: source */
public final /* synthetic */ class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SubtitleDownloadTable f66920a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ VideoSubtitleControl f66921b;

    public /* synthetic */ f(SubtitleDownloadTable subtitleDownloadTable, VideoSubtitleControl videoSubtitleControl) {
        this.f66920a = subtitleDownloadTable;
        this.f66921b = videoSubtitleControl;
    }

    public final void run() {
        VideoSubtitleControl$downloadListener$1.f(this.f66920a, this.f66921b);
    }
}
