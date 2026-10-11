/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.widget;

import com.transsion.shorttv.ui.widget.ShortTvVideoItemView;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;

public final class x0
implements Runnable {
    public final /* synthetic */ ShortTvVideoItemView a;
    public final /* synthetic */ SubtitleDownloadTable b;

    public /* synthetic */ x0(ShortTvVideoItemView shortTvVideoItemView, SubtitleDownloadTable subtitleDownloadTable) {
        this.a = shortTvVideoItemView;
        this.b = subtitleDownloadTable;
    }

    public final void run() {
        ShortTvVideoItemView shortTvVideoItemView = this.a;
        SubtitleDownloadTable subtitleDownloadTable = this.b;
        ShortTvVideoItemView.q(shortTvVideoItemView, subtitleDownloadTable);
    }
}

