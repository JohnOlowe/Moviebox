/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.popup;

import com.transsnet.downloader.dialog.DownloadReDetectorSaveDialog;
import com.transsnet.downloader.popup.PopupManager;
import com.transsnet.downloader.popup.PopupManager$handleTransferFile$1;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$LongRef;
import my.b;

public final class n
implements Function1 {
    public final /* synthetic */ Ref$LongRef a;
    public final /* synthetic */ Ref$LongRef b;
    public final /* synthetic */ PopupManager c;
    public final /* synthetic */ b d;
    public final /* synthetic */ Function2 e;
    public final /* synthetic */ DownloadReDetectorSaveDialog f;
    public final /* synthetic */ boolean g;

    public /* synthetic */ n(Ref$LongRef ref$LongRef, Ref$LongRef ref$LongRef2, PopupManager popupManager, b b9, Function2 function2, DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, boolean bl) {
        this.a = ref$LongRef;
        this.b = ref$LongRef2;
        this.c = popupManager;
        this.d = b9;
        this.e = function2;
        this.f = downloadReDetectorSaveDialog;
        this.g = bl;
    }

    public final Object invoke(Object object) {
        Ref$LongRef ref$LongRef = this.a;
        Ref$LongRef ref$LongRef2 = this.b;
        PopupManager popupManager = this.c;
        b b9 = this.d;
        Function2 function2 = this.e;
        DownloadReDetectorSaveDialog downloadReDetectorSaveDialog = this.f;
        boolean bl = this.g;
        boolean bl2 = (Boolean)object;
        return PopupManager$handleTransferFile$1.g(ref$LongRef, ref$LongRef2, popupManager, b9, function2, downloadReDetectorSaveDialog, bl, bl2);
    }
}

