/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.dialog;

import com.transsnet.downloader.ugc.dialog.UGCDownloadDialog;
import com.transsnet.downloader.ugc.util.UGCDownloadResolutionBean;
import kotlin.jvm.functions.Function0;

public final class j
implements Function0 {
    public final /* synthetic */ UGCDownloadDialog a;
    public final /* synthetic */ UGCDownloadResolutionBean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Integer d;

    public /* synthetic */ j(UGCDownloadDialog uGCDownloadDialog, UGCDownloadResolutionBean uGCDownloadResolutionBean, int n8, Integer n9) {
        this.a = uGCDownloadDialog;
        this.b = uGCDownloadResolutionBean;
        this.c = n8;
        this.d = n9;
    }

    public final Object invoke() {
        UGCDownloadDialog uGCDownloadDialog = this.a;
        UGCDownloadResolutionBean uGCDownloadResolutionBean = this.b;
        int n8 = this.c;
        Integer n9 = this.d;
        return UGCDownloadDialog.B0(uGCDownloadDialog, uGCDownloadResolutionBean, n8, n9);
    }
}

