package com.transsnet.downloader.popup;

import com.transsnet.downloader.dialog.DownloadReDetectorSaveDialog;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import my.b;

/* compiled from: source */
public final /* synthetic */ class p implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PopupManager f71559a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function2 f71560b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ b f71561c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f71562d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ DownloadReDetectorSaveDialog f71563e;

    public /* synthetic */ p(PopupManager popupManager, Function2 function2, b bVar, boolean z10, DownloadReDetectorSaveDialog downloadReDetectorSaveDialog) {
        this.f71559a = popupManager;
        this.f71560b = function2;
        this.f71561c = bVar;
        this.f71562d = z10;
        this.f71563e = downloadReDetectorSaveDialog;
    }

    public final Object invoke(Object obj) {
        return PopupManager$handleTransferFile$1.l(this.f71559a, this.f71560b, this.f71561c, this.f71562d, this.f71563e, ((Boolean) obj).booleanValue());
    }
}
