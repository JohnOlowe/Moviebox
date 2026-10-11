/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import android.view.View;
import com.transsnet.downloader.ugc.fragment.UGCMyDownloadsFragment$b;

public final class o0
implements View.OnClickListener {
    public final /* synthetic */ UGCMyDownloadsFragment$b a;
    public final /* synthetic */ int b;

    public /* synthetic */ o0(UGCMyDownloadsFragment$b uGCMyDownloadsFragment$b, int n8) {
        this.a = uGCMyDownloadsFragment$b;
        this.b = n8;
    }

    public final void onClick(View view) {
        UGCMyDownloadsFragment$b uGCMyDownloadsFragment$b = this.a;
        int n8 = this.b;
        UGCMyDownloadsFragment$b.i(uGCMyDownloadsFragment$b, n8, view);
    }
}

