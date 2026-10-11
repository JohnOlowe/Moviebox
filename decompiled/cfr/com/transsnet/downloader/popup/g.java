/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.popup;

import android.content.Context;
import com.transsnet.downloader.dialog.DownloadReDetectorSaveDialog;
import com.transsnet.downloader.popup.PopupManager;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import my.b;

public final class g
implements Function1 {
    public final /* synthetic */ PopupManager a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ DownloadReDetectorSaveDialog c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Function2 e;

    public /* synthetic */ g(PopupManager popupManager, Context context, DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, boolean bl, Function2 function2) {
        this.a = popupManager;
        this.b = context;
        this.c = downloadReDetectorSaveDialog;
        this.d = bl;
        this.e = function2;
    }

    public final Object invoke(Object object) {
        PopupManager popupManager = this.a;
        Context context = this.b;
        DownloadReDetectorSaveDialog downloadReDetectorSaveDialog = this.c;
        boolean bl = this.d;
        Function2 function2 = this.e;
        Object object2 = object;
        object2 = (b)object;
        return PopupManager.j(popupManager, context, downloadReDetectorSaveDialog, bl, function2, (b)object2);
    }
}

