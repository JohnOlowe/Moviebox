package com.transsion.subtitle.fragment;

import com.transsion.subtitle_download.db.SubtitleDownloadTable;

/* compiled from: source */
public final /* synthetic */ class z implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SubtitleSelectListFragment f67033a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SubtitleDownloadTable f67034b;

    public /* synthetic */ z(SubtitleSelectListFragment subtitleSelectListFragment, SubtitleDownloadTable subtitleDownloadTable) {
        this.f67033a = subtitleSelectListFragment;
        this.f67034b = subtitleDownloadTable;
    }

    public final void run() {
        SubtitleSelectListFragment.D0(this.f67033a, this.f67034b);
    }
}
