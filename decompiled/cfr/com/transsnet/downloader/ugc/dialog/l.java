/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.dialog;

import com.transsion.ugcvideodetail.api.bean.UGCVideoDownload;
import com.transsnet.downloader.ugc.dialog.UGCDownloadDialog;
import kotlin.jvm.functions.Function1;

public final class l
implements Function1 {
    public final /* synthetic */ UGCDownloadDialog a;

    public /* synthetic */ l(UGCDownloadDialog uGCDownloadDialog) {
        this.a = uGCDownloadDialog;
    }

    public final Object invoke(Object object) {
        UGCDownloadDialog uGCDownloadDialog = this.a;
        object = (UGCVideoDownload)object;
        return UGCDownloadDialog.D0(uGCDownloadDialog, (UGCVideoDownload)object);
    }
}

