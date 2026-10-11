/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.popup;

import com.transsnet.downloader.dialog.DownloadReDetectorSaveDialog;
import com.transsnet.downloader.popup.PopupManager;
import com.transsnet.downloader.popup.PopupManager$handleTransferFile$1;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import my.b;

public final class p
implements Function1 {
    public final /* synthetic */ PopupManager a;
    public final /* synthetic */ Function2 b;
    public final /* synthetic */ b c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ DownloadReDetectorSaveDialog e;

    public /* synthetic */ p(PopupManager popupManager, Function2 function2, b b9, boolean bl, DownloadReDetectorSaveDialog downloadReDetectorSaveDialog) {
        this.a = popupManager;
        this.b = function2;
        this.c = b9;
        this.d = bl;
        this.e = downloadReDetectorSaveDialog;
    }

    public final Object invoke(Object object) {
        PopupManager popupManager = this.a;
        Function2 function2 = this.b;
        b b9 = this.c;
        boolean bl = this.d;
        DownloadReDetectorSaveDialog downloadReDetectorSaveDialog = this.e;
        boolean bl2 = (Boolean)object;
        return PopupManager$handleTransferFile$1.a(popupManager, function2, b9, bl, downloadReDetectorSaveDialog, bl2);
    }
}

