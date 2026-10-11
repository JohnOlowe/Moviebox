/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import android.view.View;
import com.transsnet.downloader.ugc.fragment.UGCDownloadManagerFragment$a;

public final class k
implements View.OnClickListener {
    public final /* synthetic */ UGCDownloadManagerFragment$a a;
    public final /* synthetic */ int b;

    public /* synthetic */ k(UGCDownloadManagerFragment$a uGCDownloadManagerFragment$a, int n8) {
        this.a = uGCDownloadManagerFragment$a;
        this.b = n8;
    }

    public final void onClick(View view) {
        UGCDownloadManagerFragment$a uGCDownloadManagerFragment$a = this.a;
        int n8 = this.b;
        UGCDownloadManagerFragment$a.i(uGCDownloadManagerFragment$a, n8, view);
    }
}

