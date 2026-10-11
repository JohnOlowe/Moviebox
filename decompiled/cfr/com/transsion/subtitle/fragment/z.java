/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.fragment;

import com.transsion.subtitle.fragment.SubtitleSelectListFragment;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;

public final class z
implements Runnable {
    public final /* synthetic */ SubtitleSelectListFragment a;
    public final /* synthetic */ SubtitleDownloadTable b;

    public /* synthetic */ z(SubtitleSelectListFragment subtitleSelectListFragment, SubtitleDownloadTable subtitleDownloadTable) {
        this.a = subtitleSelectListFragment;
        this.b = subtitleDownloadTable;
    }

    public final void run() {
        SubtitleSelectListFragment subtitleSelectListFragment = this.a;
        SubtitleDownloadTable subtitleDownloadTable = this.b;
        SubtitleSelectListFragment.i0(subtitleSelectListFragment, subtitleDownloadTable);
    }
}

