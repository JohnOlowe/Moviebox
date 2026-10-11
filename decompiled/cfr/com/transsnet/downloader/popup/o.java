/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.popup;

import com.transsnet.downloader.dialog.DownloadReDetectorSaveDialog;
import com.transsnet.downloader.popup.PopupManager;
import com.transsnet.downloader.popup.PopupManager$handleTransferFile$1;
import kotlin.jvm.functions.Function2;

public final class o
implements Function2 {
    public final /* synthetic */ DownloadReDetectorSaveDialog a;
    public final /* synthetic */ PopupManager b;

    public /* synthetic */ o(DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, PopupManager popupManager) {
        this.a = downloadReDetectorSaveDialog;
        this.b = popupManager;
    }

    public final Object invoke(Object object, Object object2) {
        DownloadReDetectorSaveDialog downloadReDetectorSaveDialog = this.a;
        PopupManager popupManager = this.b;
        long l8 = (Long)object;
        long l9 = (Long)object2;
        return PopupManager$handleTransferFile$1.d(downloadReDetectorSaveDialog, popupManager, l8, l9);
    }
}

