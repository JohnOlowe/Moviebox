package com.transsnet.downloader;

import androidx.fragment.app.FragmentActivity;
import com.transsion.baselib.db.download.DownloadBean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final /* synthetic */ class k implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadManagerApi f71471a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f71472b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DownloadBean f71473c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f71474d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f71475e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ String f71476f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ String f71477g;

    public /* synthetic */ k(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, DownloadBean downloadBean, String str, Ref.ObjectRef objectRef, String str2, String str3) {
        this.f71471a = downloadManagerApi;
        this.f71472b = fragmentActivity;
        this.f71473c = downloadBean;
        this.f71474d = str;
        this.f71475e = objectRef;
        this.f71476f = str2;
        this.f71477g = str3;
    }

    public final Object invoke() {
        return DownloadManagerApi.S(this.f71471a, this.f71472b, this.f71473c, this.f71474d, this.f71475e, this.f71476f, this.f71477g);
    }
}
