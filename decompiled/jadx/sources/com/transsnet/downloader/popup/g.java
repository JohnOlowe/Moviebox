package com.transsnet.downloader.popup;

import android.content.Context;
import com.transsnet.downloader.dialog.DownloadReDetectorSaveDialog;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import my.b;

/* compiled from: source */
public final /* synthetic */ class g implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PopupManager f71535a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f71536b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DownloadReDetectorSaveDialog f71537c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f71538d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Function2 f71539e;

    public /* synthetic */ g(PopupManager popupManager, Context context, DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, boolean z10, Function2 function2) {
        this.f71535a = popupManager;
        this.f71536b = context;
        this.f71537c = downloadReDetectorSaveDialog;
        this.f71538d = z10;
        this.f71539e = function2;
    }

    public final Object invoke(Object obj) {
        return PopupManager.O(this.f71535a, this.f71536b, this.f71537c, this.f71538d, this.f71539e, (b) obj);
    }
}
