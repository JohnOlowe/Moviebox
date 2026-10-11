/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.fragment;

import com.transsion.subtitle.fragment.SubtitleSearchResultListFragment;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;

public final class s
implements Runnable {
    public final /* synthetic */ SubtitleSearchResultListFragment a;
    public final /* synthetic */ SubtitleDownloadTable b;

    public /* synthetic */ s(SubtitleSearchResultListFragment subtitleSearchResultListFragment, SubtitleDownloadTable subtitleDownloadTable) {
        this.a = subtitleSearchResultListFragment;
        this.b = subtitleDownloadTable;
    }

    public final void run() {
        SubtitleSearchResultListFragment subtitleSearchResultListFragment = this.a;
        SubtitleDownloadTable subtitleDownloadTable = this.b;
        SubtitleSearchResultListFragment.t0(subtitleSearchResultListFragment, subtitleDownloadTable);
    }
}

