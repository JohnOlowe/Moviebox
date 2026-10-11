package com.transsnet.downloader.popup;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.dialog.DownloadReDetectorSaveDialog;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final /* synthetic */ class m implements Function2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Map f71545a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DownloadBean f71546b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Ref.LongRef f71547c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Ref.LongRef f71548d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ DownloadReDetectorSaveDialog f71549e;

    public /* synthetic */ m(Map map, DownloadBean downloadBean, Ref.LongRef longRef, Ref.LongRef longRef2, DownloadReDetectorSaveDialog downloadReDetectorSaveDialog) {
        this.f71545a = map;
        this.f71546b = downloadBean;
        this.f71547c = longRef;
        this.f71548d = longRef2;
        this.f71549e = downloadReDetectorSaveDialog;
    }

    public final Object invoke(Object obj, Object obj2) {
        return PopupManager$handleTransferFile$1.i(this.f71545a, this.f71546b, this.f71547c, this.f71548d, this.f71549e, ((Long) obj).longValue(), ((Long) obj2).longValue());
    }
}
