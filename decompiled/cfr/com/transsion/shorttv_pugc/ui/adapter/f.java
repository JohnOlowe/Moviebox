/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter;

import android.view.View;
import com.transsion.shorttv_pugc.ui.adapter.ShortTvDownloadEpListAdapter;
import ot.c;

public final class f
implements View.OnClickListener {
    public final /* synthetic */ ShortTvDownloadEpListAdapter a;
    public final /* synthetic */ c b;

    public /* synthetic */ f(ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter, c c9) {
        this.a = shortTvDownloadEpListAdapter;
        this.b = c9;
    }

    public final void onClick(View view) {
        ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter = this.a;
        c c9 = this.b;
        ShortTvDownloadEpListAdapter.g(shortTvDownloadEpListAdapter, c9, view);
    }
}

