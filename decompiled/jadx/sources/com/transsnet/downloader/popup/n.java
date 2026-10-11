package com.transsnet.downloader.popup;

import com.transsnet.downloader.dialog.DownloadReDetectorSaveDialog;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import my.b;

/* compiled from: source */
public final /* synthetic */ class n implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ref.LongRef f71550a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Ref.LongRef f71551b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ PopupManager f71552c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ b f71553d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Function2 f71554e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ DownloadReDetectorSaveDialog f71555f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ boolean f71556g;

    public /* synthetic */ n(Ref.LongRef longRef, Ref.LongRef longRef2, PopupManager popupManager, b bVar, Function2 function2, DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, boolean z10) {
        this.f71550a = longRef;
        this.f71551b = longRef2;
        this.f71552c = popupManager;
        this.f71553d = bVar;
        this.f71554e = function2;
        this.f71555f = downloadReDetectorSaveDialog;
        this.f71556g = z10;
    }

    public final Object invoke(Object obj) {
        return PopupManager$handleTransferFile$1.j(this.f71550a, this.f71551b, this.f71552c, this.f71553d, this.f71554e, this.f71555f, this.f71556g, ((Boolean) obj).booleanValue());
    }
}
