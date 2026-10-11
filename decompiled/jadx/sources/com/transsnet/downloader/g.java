package com.transsnet.downloader;

import androidx.fragment.app.FragmentActivity;
import com.transsion.baselib.db.download.DownloadBean;
import kotlin.jvm.functions.Function4;

/* compiled from: source */
public final /* synthetic */ class g implements Function4 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadManagerApi f71446a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f71447b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f71448c;

    public /* synthetic */ g(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, String str) {
        this.f71446a = downloadManagerApi;
        this.f71447b = fragmentActivity;
        this.f71448c = str;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return DownloadManagerApi.J(this.f71446a, this.f71447b, this.f71448c, ((Integer) obj).intValue(), (String) obj2, (DownloadBean) obj3, ((Boolean) obj4).booleanValue());
    }
}
