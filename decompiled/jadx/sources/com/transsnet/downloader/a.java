package com.transsnet.downloader;

import androidx.fragment.app.FragmentActivity;
import com.transsion.baselib.db.download.DownloadBean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final /* synthetic */ class a implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadManagerApi f70504a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f70505b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DownloadBean f70506c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f70507d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f70508e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ String f70509f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ String f70510g;

    public /* synthetic */ a(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, DownloadBean downloadBean, String str, Ref.ObjectRef objectRef, String str2, String str3) {
        this.f70504a = downloadManagerApi;
        this.f70505b = fragmentActivity;
        this.f70506c = downloadBean;
        this.f70507d = str;
        this.f70508e = objectRef;
        this.f70509f = str2;
        this.f70510g = str3;
    }

    public final Object invoke() {
        return DownloadManagerApi.Q(this.f70504a, this.f70505b, this.f70506c, this.f70507d, this.f70508e, this.f70509f, this.f70510g);
    }
}
