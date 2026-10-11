/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.dialog;

import com.transsnet.downloader.dialog.DownloadReDetectorSaveDialog;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class w
implements Function1 {
    public final /* synthetic */ DownloadReDetectorSaveDialog a;

    public /* synthetic */ w(DownloadReDetectorSaveDialog downloadReDetectorSaveDialog) {
        this.a = downloadReDetectorSaveDialog;
    }

    public final Object invoke(Object object) {
        DownloadReDetectorSaveDialog downloadReDetectorSaveDialog = this.a;
        object = (List)object;
        return DownloadReDetectorSaveDialog.p0(downloadReDetectorSaveDialog, (List)object);
    }
}

