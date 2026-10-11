package com.transsion.subtitle.fragment;

import com.transsion.subtitle_download.db.SubtitleDownloadTable;

/* compiled from: source */
public final /* synthetic */ class r implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SubtitleSearchResultListFragment f67023a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SubtitleDownloadTable f67024b;

    public /* synthetic */ r(SubtitleSearchResultListFragment subtitleSearchResultListFragment, SubtitleDownloadTable subtitleDownloadTable) {
        this.f67023a = subtitleSearchResultListFragment;
        this.f67024b = subtitleDownloadTable;
    }

    public final void run() {
        SubtitleSearchResultListFragment.N0(this.f67023a, this.f67024b);
    }
}
