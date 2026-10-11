package com.transsnet.downloader;

import androidx.fragment.app.FragmentActivity;
import com.transsion.baselib.db.download.DownloadBean;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class f implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f70838a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f70839b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f70840c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ DownloadBean f70841d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ DownloadManagerApi f70842e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ String f70843f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ String f70844g;

    public /* synthetic */ f(FragmentActivity fragmentActivity, String str, String str2, DownloadBean downloadBean, DownloadManagerApi downloadManagerApi, String str3, String str4) {
        this.f70838a = fragmentActivity;
        this.f70839b = str;
        this.f70840c = str2;
        this.f70841d = downloadBean;
        this.f70842e = downloadManagerApi;
        this.f70843f = str3;
        this.f70844g = str4;
    }

    public final Object invoke(Object obj) {
        return DownloadManagerApi.j0(this.f70838a, this.f70839b, this.f70840c, this.f70841d, this.f70842e, this.f70843f, this.f70844g, (DownloadBean) obj);
    }
}
