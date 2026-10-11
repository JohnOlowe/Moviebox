/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.dialog;

import com.transsnet.downloader.ugc.dialog.UGCDownloadDialog;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class b
implements Function1 {
    public final /* synthetic */ UGCDownloadDialog a;

    public /* synthetic */ b(UGCDownloadDialog uGCDownloadDialog) {
        this.a = uGCDownloadDialog;
    }

    public final Object invoke(Object object) {
        UGCDownloadDialog uGCDownloadDialog = this.a;
        object = (List)object;
        return UGCDownloadDialog.y0(uGCDownloadDialog, (List)object);
    }
}

