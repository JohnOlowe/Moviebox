package com.transsnet.downloader;

import androidx.fragment.app.FragmentActivity;
import com.transsion.baselib.db.download.DownloadBean;
import kotlin.jvm.functions.Function4;

/* compiled from: source */
public final /* synthetic */ class d implements Function4 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function4 f70718a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DownloadManagerApi f70719b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f70720c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f70721d;

    public /* synthetic */ d(Function4 function4, DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, String str) {
        this.f70718a = function4;
        this.f70719b = downloadManagerApi;
        this.f70720c = fragmentActivity;
        this.f70721d = str;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return DownloadManagerApi.h0(this.f70718a, this.f70719b, this.f70720c, this.f70721d, ((Integer) obj).intValue(), (String) obj2, (DownloadBean) obj3, ((Boolean) obj4).booleanValue());
    }
}
