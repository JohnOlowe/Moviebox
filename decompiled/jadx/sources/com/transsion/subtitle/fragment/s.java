package com.transsion.subtitle.fragment;

import com.transsion.subtitle_download.db.SubtitleDownloadTable;

/* compiled from: source */
public final /* synthetic */ class s implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SubtitleSearchResultListFragment f67025a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SubtitleDownloadTable f67026b;

    public /* synthetic */ s(SubtitleSearchResultListFragment subtitleSearchResultListFragment, SubtitleDownloadTable subtitleDownloadTable) {
        this.f67025a = subtitleSearchResultListFragment;
        this.f67026b = subtitleDownloadTable;
    }

    public final void run() {
        SubtitleSearchResultListFragment.O0(this.f67025a, this.f67026b);
    }
}
