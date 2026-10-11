/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle;

import com.transsion.subtitle.VideoSubtitleControl;
import com.transsion.subtitle.VideoSubtitleControl$downloadListener$1;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;

public final class f
implements Runnable {
    public final /* synthetic */ SubtitleDownloadTable a;
    public final /* synthetic */ VideoSubtitleControl b;

    public /* synthetic */ f(SubtitleDownloadTable subtitleDownloadTable, VideoSubtitleControl videoSubtitleControl) {
        this.a = subtitleDownloadTable;
        this.b = videoSubtitleControl;
    }

    public final void run() {
        SubtitleDownloadTable subtitleDownloadTable = this.a;
        VideoSubtitleControl videoSubtitleControl = this.b;
        VideoSubtitleControl$downloadListener$1.a(subtitleDownloadTable, videoSubtitleControl);
    }
}

