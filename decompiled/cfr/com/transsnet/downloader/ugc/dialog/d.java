/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.dialog;

import com.transsnet.downloader.ugc.dialog.UGCDownloadDialog;
import java.util.Set;
import kotlin.jvm.functions.Function1;

public final class d
implements Function1 {
    public final /* synthetic */ UGCDownloadDialog a;

    public /* synthetic */ d(UGCDownloadDialog uGCDownloadDialog) {
        this.a = uGCDownloadDialog;
    }

    public final Object invoke(Object object) {
        UGCDownloadDialog uGCDownloadDialog = this.a;
        object = (Set)object;
        return UGCDownloadDialog.v0(uGCDownloadDialog, (Set)object);
    }
}

