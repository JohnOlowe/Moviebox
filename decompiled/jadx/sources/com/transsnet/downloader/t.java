package com.transsnet.downloader;

import android.content.Context;
import com.transsion.baselib.db.download.DownloadBean;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class t implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadManagerApi f71586a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f71587b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f71588c;

    public /* synthetic */ t(DownloadManagerApi downloadManagerApi, Context context, String str) {
        this.f71586a = downloadManagerApi;
        this.f71587b = context;
        this.f71588c = str;
    }

    public final Object invoke(Object obj) {
        return DownloadManagerApi$playNow$1.d(this.f71586a, this.f71587b, this.f71588c, (DownloadBean) obj);
    }
}
