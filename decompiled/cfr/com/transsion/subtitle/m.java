/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.subtitle.VideoSubtitleManagerImp;
import kotlin.jvm.functions.Function1;

public final class m
implements Function1 {
    public final /* synthetic */ VideoSubtitleManagerImp a;
    public final /* synthetic */ Function1 b;
    public final /* synthetic */ DownloadBean c;

    public /* synthetic */ m(VideoSubtitleManagerImp videoSubtitleManagerImp, Function1 function1, DownloadBean downloadBean) {
        this.a = videoSubtitleManagerImp;
        this.b = function1;
        this.c = downloadBean;
    }

    public final Object invoke(Object object) {
        VideoSubtitleManagerImp videoSubtitleManagerImp = this.a;
        Function1 function1 = this.b;
        DownloadBean downloadBean = this.c;
        boolean bl = (Boolean)object;
        return VideoSubtitleManagerImp.n(videoSubtitleManagerImp, function1, downloadBean, bl);
    }
}

