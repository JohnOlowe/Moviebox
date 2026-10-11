/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsnet.downloader.widget.DownloadShortTvEpItemView;
import kotlin.jvm.internal.Intrinsics;

public final class DownloadShortTvEpListAdapter$EpisodeViewHolder
extends BaseViewHolder {
    private final DownloadShortTvEpItemView a;

    public DownloadShortTvEpListAdapter$EpisodeViewHolder(DownloadShortTvEpItemView downloadShortTvEpItemView) {
        Intrinsics.h(downloadShortTvEpItemView, "view");
        super(downloadShortTvEpItemView);
        this.a = downloadShortTvEpItemView;
    }

    public final DownloadShortTvEpItemView f() {
        return this.a;
    }
}

