package com.transsnet.downloader;

import androidx.fragment.app.FragmentActivity;
import com.transsion.baselib.db.download.DownloadBean;
import kotlin.jvm.functions.Function4;

/* compiled from: source */
public final /* synthetic */ class j implements Function4 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadManagerApi f71468a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f71469b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f71470c;

    public /* synthetic */ j(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, String str) {
        this.f71468a = downloadManagerApi;
        this.f71469b = fragmentActivity;
        this.f71470c = str;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return DownloadManagerApi.b0(this.f71468a, this.f71469b, this.f71470c, ((Integer) obj).intValue(), (String) obj2, (DownloadBean) obj3, ((Boolean) obj4).booleanValue());
    }
}
