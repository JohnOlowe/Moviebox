package com.transsion.subtitle;

import com.transsion.baselib.db.download.DownloadBean;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class l implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoSubtitleManagerImp f67078a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function1 f67079b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DownloadBean f67080c;

    public /* synthetic */ l(VideoSubtitleManagerImp videoSubtitleManagerImp, Function1 function1, DownloadBean downloadBean) {
        this.f67078a = videoSubtitleManagerImp;
        this.f67079b = function1;
        this.f67080c = downloadBean;
    }

    public final Object invoke(Object obj) {
        return VideoSubtitleManagerImp.v(this.f67078a, this.f67079b, this.f67080c, ((Boolean) obj).booleanValue());
    }
}
