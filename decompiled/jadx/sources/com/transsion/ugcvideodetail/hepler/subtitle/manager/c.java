package com.transsion.ugcvideodetail.hepler.subtitle.manager;

import com.transsion.baselib.db.download.DownloadBean;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class c implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ UGCVideoSubtitleManagerImp f68541a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function1 f68542b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DownloadBean f68543c;

    public /* synthetic */ c(UGCVideoSubtitleManagerImp uGCVideoSubtitleManagerImp, Function1 function1, DownloadBean downloadBean) {
        this.f68541a = uGCVideoSubtitleManagerImp;
        this.f68542b = function1;
        this.f68543c = downloadBean;
    }

    public final Object invoke(Object obj) {
        return UGCVideoSubtitleManagerImp.m(this.f68541a, this.f68542b, this.f68543c, ((Boolean) obj).booleanValue());
    }
}
