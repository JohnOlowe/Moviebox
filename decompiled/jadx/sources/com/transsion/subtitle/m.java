package com.transsion.subtitle;

import com.transsion.baselib.db.download.DownloadBean;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class m implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoSubtitleManagerImp f67081a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function1 f67082b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DownloadBean f67083c;

    public /* synthetic */ m(VideoSubtitleManagerImp videoSubtitleManagerImp, Function1 function1, DownloadBean downloadBean) {
        this.f67081a = videoSubtitleManagerImp;
        this.f67082b = function1;
        this.f67083c = downloadBean;
    }

    public final Object invoke(Object obj) {
        return VideoSubtitleManagerImp.x(this.f67081a, this.f67082b, this.f67083c, ((Boolean) obj).booleanValue());
    }
}
