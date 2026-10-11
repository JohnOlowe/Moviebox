/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter;

import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv_pugc.ui.widget.ShortTvDownloadEpItemView;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvDownloadEpListAdapter$EpisodeViewHolder
extends BaseViewHolder {
    private final ShortTvDownloadEpItemView a;

    public ShortTvDownloadEpListAdapter$EpisodeViewHolder(ShortTvDownloadEpItemView shortTvDownloadEpItemView) {
        Intrinsics.h(shortTvDownloadEpItemView, "view");
        super(shortTvDownloadEpItemView);
        this.a = shortTvDownloadEpItemView;
    }

    public final ShortTvDownloadEpItemView f() {
        return this.a;
    }
}

