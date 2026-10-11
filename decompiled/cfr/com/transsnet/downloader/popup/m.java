/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.popup;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.dialog.DownloadReDetectorSaveDialog;
import com.transsnet.downloader.popup.PopupManager$handleTransferFile$1;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$LongRef;

public final class m
implements Function2 {
    public final /* synthetic */ Map a;
    public final /* synthetic */ DownloadBean b;
    public final /* synthetic */ Ref$LongRef c;
    public final /* synthetic */ Ref$LongRef d;
    public final /* synthetic */ DownloadReDetectorSaveDialog e;

    public /* synthetic */ m(Map map2, DownloadBean downloadBean, Ref$LongRef ref$LongRef, Ref$LongRef ref$LongRef2, DownloadReDetectorSaveDialog downloadReDetectorSaveDialog) {
        this.a = map2;
        this.b = downloadBean;
        this.c = ref$LongRef;
        this.d = ref$LongRef2;
        this.e = downloadReDetectorSaveDialog;
    }

    public final Object invoke(Object object, Object object2) {
        Map map2 = this.a;
        DownloadBean downloadBean = this.b;
        Ref$LongRef ref$LongRef = this.c;
        Ref$LongRef ref$LongRef2 = this.d;
        DownloadReDetectorSaveDialog downloadReDetectorSaveDialog = this.e;
        long l8 = (Long)object;
        long l9 = (Long)object2;
        return PopupManager$handleTransferFile$1.h(map2, downloadBean, ref$LongRef, ref$LongRef2, downloadReDetectorSaveDialog, l8, l9);
    }
}

