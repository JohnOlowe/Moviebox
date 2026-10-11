package com.transsnet.downloader;

import androidx.fragment.app.FragmentActivity;
import com.transsion.moviedetailapi.bean.Subject;
import kotlin.jvm.functions.Function0;

/* compiled from: source */
public final /* synthetic */ class i implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f71459a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f71460b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f71461c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Subject f71462d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ String f71463e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ String f71464f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ String f71465g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f71466h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ DownloadManagerApi f71467i;

    public /* synthetic */ i(FragmentActivity fragmentActivity, String str, String str2, Subject subject, String str3, String str4, String str5, String str6, DownloadManagerApi downloadManagerApi) {
        this.f71459a = fragmentActivity;
        this.f71460b = str;
        this.f71461c = str2;
        this.f71462d = subject;
        this.f71463e = str3;
        this.f71464f = str4;
        this.f71465g = str5;
        this.f71466h = str6;
        this.f71467i = downloadManagerApi;
    }

    public final Object invoke() {
        return DownloadManagerApi.a0(this.f71459a, this.f71460b, this.f71461c, this.f71462d, this.f71463e, this.f71464f, this.f71465g, this.f71466h, this.f71467i);
    }
}
