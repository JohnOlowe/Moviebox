/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.adapter;

import android.view.View;
import com.transsion.shorttv.ui.adapter.ShortTvDownloadEpListAdapter;
import js.d;

public final class i
implements View.OnClickListener {
    public final /* synthetic */ ShortTvDownloadEpListAdapter a;
    public final /* synthetic */ d b;

    public /* synthetic */ i(ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter, d d9) {
        this.a = shortTvDownloadEpListAdapter;
        this.b = d9;
    }

    public final void onClick(View view) {
        ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter = this.a;
        d d9 = this.b;
        ShortTvDownloadEpListAdapter.g(shortTvDownloadEpListAdapter, d9, view);
    }
}

