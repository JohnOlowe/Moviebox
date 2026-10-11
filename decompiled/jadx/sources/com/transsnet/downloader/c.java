package com.transsnet.downloader;

import androidx.fragment.app.FragmentActivity;
import com.transsion.baselib.db.download.DownloadBean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final /* synthetic */ class c implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadManagerApi f70652a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f70653b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DownloadBean f70654c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f70655d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f70656e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ String f70657f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ String f70658g;

    public /* synthetic */ c(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, DownloadBean downloadBean, String str, Ref.ObjectRef objectRef, String str2, String str3) {
        this.f70652a = downloadManagerApi;
        this.f70653b = fragmentActivity;
        this.f70654c = downloadBean;
        this.f70655d = str;
        this.f70656e = objectRef;
        this.f70657f = str2;
        this.f70658g = str3;
    }

    public final Object invoke() {
        return DownloadManagerApi.R(this.f70652a, this.f70653b, this.f70654c, this.f70655d, this.f70656e, this.f70657f, this.f70658g);
    }
}
