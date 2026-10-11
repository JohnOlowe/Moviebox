package com.transsnet.downloader;

import androidx.fragment.app.FragmentActivity;
import com.transsion.baselib.db.download.DownloadBean;
import kotlin.jvm.functions.Function4;

/* compiled from: source */
public final /* synthetic */ class h implements Function4 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadManagerApi f71456a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f71457b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f71458c;

    public /* synthetic */ h(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, String str) {
        this.f71456a = downloadManagerApi;
        this.f71457b = fragmentActivity;
        this.f71458c = str;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return DownloadManagerApi.k0(this.f71456a, this.f71457b, this.f71458c, ((Integer) obj).intValue(), (String) obj2, (DownloadBean) obj3, ((Boolean) obj4).booleanValue());
    }
}
