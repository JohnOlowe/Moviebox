/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import android.view.View;
import com.transsnet.downloader.ugc.fragment.UGCDownloadedAppFragment$b;

public final class t
implements View.OnClickListener {
    public final /* synthetic */ UGCDownloadedAppFragment$b a;
    public final /* synthetic */ int b;

    public /* synthetic */ t(UGCDownloadedAppFragment$b uGCDownloadedAppFragment$b, int n8) {
        this.a = uGCDownloadedAppFragment$b;
        this.b = n8;
    }

    public final void onClick(View view) {
        UGCDownloadedAppFragment$b uGCDownloadedAppFragment$b = this.a;
        int n8 = this.b;
        UGCDownloadedAppFragment$b.i(uGCDownloadedAppFragment$b, n8, view);
    }
}

