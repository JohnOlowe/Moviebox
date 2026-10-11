/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.hepler.subtitle;

import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.ugcvideodetail.hepler.subtitle.UGCImmVideoSubtitleControlImp;
import com.transsion.ugcvideodetail.hepler.subtitle.UGCImmVideoSubtitleControlImp$downloadListener$1;

public final class d
implements Runnable {
    public final /* synthetic */ SubtitleDownloadTable a;
    public final /* synthetic */ UGCImmVideoSubtitleControlImp b;

    public /* synthetic */ d(SubtitleDownloadTable subtitleDownloadTable, UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp) {
        this.a = subtitleDownloadTable;
        this.b = uGCImmVideoSubtitleControlImp;
    }

    public final void run() {
        SubtitleDownloadTable subtitleDownloadTable = this.a;
        UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp = this.b;
        UGCImmVideoSubtitleControlImp$downloadListener$1.a(subtitleDownloadTable, uGCImmVideoSubtitleControlImp);
    }
}

