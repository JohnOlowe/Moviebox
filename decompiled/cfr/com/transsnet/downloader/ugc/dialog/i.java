/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.dialog;

import com.transsnet.downloader.ugc.dialog.UGCDownloadDialog;
import com.transsnet.downloader.ugc.util.UGCDownloadResolutionBean;
import kotlin.jvm.functions.Function1;

public final class i
implements Function1 {
    public final /* synthetic */ UGCDownloadDialog a;

    public /* synthetic */ i(UGCDownloadDialog uGCDownloadDialog) {
        this.a = uGCDownloadDialog;
    }

    public final Object invoke(Object object) {
        UGCDownloadDialog uGCDownloadDialog = this.a;
        object = (UGCDownloadResolutionBean)object;
        return UGCDownloadDialog.t0(uGCDownloadDialog, (UGCDownloadResolutionBean)object);
    }
}

