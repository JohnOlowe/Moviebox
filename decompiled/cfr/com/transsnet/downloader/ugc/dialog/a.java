/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.dialog;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsnet.downloader.ugc.adapter.b;
import com.transsnet.downloader.ugc.dialog.UGCDownloadDialog;
import p6.d;

public final class a
implements d {
    public final /* synthetic */ UGCDownloadDialog a;
    public final /* synthetic */ b b;

    public /* synthetic */ a(UGCDownloadDialog uGCDownloadDialog, b b9) {
        this.a = uGCDownloadDialog;
        this.b = b9;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        UGCDownloadDialog uGCDownloadDialog = this.a;
        b b9 = this.b;
        UGCDownloadDialog.H0(uGCDownloadDialog, b9, baseQuickAdapter, view, n8);
    }
}

