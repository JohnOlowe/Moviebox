package com.transsion.subtitle;

import com.transsion.baselib.db.download.DownloadBean;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class k implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoSubtitleManagerImp f67075a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function1 f67076b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DownloadBean f67077c;

    public /* synthetic */ k(VideoSubtitleManagerImp videoSubtitleManagerImp, Function1 function1, DownloadBean downloadBean) {
        this.f67075a = videoSubtitleManagerImp;
        this.f67076b = function1;
        this.f67077c = downloadBean;
    }

    public final Object invoke(Object obj) {
        return VideoSubtitleManagerImp.z(this.f67075a, this.f67076b, this.f67077c, ((Boolean) obj).booleanValue());
    }
}
