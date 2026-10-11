/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.subtitle;

import com.transsion.shorttv.subtitle.ShortTVSubtitleControlImp;
import com.transsion.shorttv.subtitle.ShortTVSubtitleControlImp$downloadListener$1;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;

public final class d
implements Runnable {
    public final /* synthetic */ SubtitleDownloadTable a;
    public final /* synthetic */ ShortTVSubtitleControlImp b;

    public /* synthetic */ d(SubtitleDownloadTable subtitleDownloadTable, ShortTVSubtitleControlImp shortTVSubtitleControlImp) {
        this.a = subtitleDownloadTable;
        this.b = shortTVSubtitleControlImp;
    }

    public final void run() {
        SubtitleDownloadTable subtitleDownloadTable = this.a;
        ShortTVSubtitleControlImp shortTVSubtitleControlImp = this.b;
        ShortTVSubtitleControlImp$downloadListener$1.a(subtitleDownloadTable, shortTVSubtitleControlImp);
    }
}

