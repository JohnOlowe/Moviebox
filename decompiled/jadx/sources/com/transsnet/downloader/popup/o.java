package com.transsnet.downloader.popup;

import com.transsnet.downloader.dialog.DownloadReDetectorSaveDialog;
import kotlin.jvm.functions.Function2;

/* compiled from: source */
public final /* synthetic */ class o implements Function2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadReDetectorSaveDialog f71557a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PopupManager f71558b;

    public /* synthetic */ o(DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, PopupManager popupManager) {
        this.f71557a = downloadReDetectorSaveDialog;
        this.f71558b = popupManager;
    }

    public final Object invoke(Object obj, Object obj2) {
        return PopupManager$handleTransferFile$1.k(this.f71557a, this.f71558b, ((Long) obj).longValue(), ((Long) obj2).longValue());
    }
}
