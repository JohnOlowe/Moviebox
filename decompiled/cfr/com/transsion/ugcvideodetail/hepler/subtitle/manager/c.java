/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.hepler.subtitle.manager;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.ugcvideodetail.hepler.subtitle.manager.UGCVideoSubtitleManagerImp;
import kotlin.jvm.functions.Function1;

public final class c
implements Function1 {
    public final /* synthetic */ UGCVideoSubtitleManagerImp a;
    public final /* synthetic */ Function1 b;
    public final /* synthetic */ DownloadBean c;

    public /* synthetic */ c(UGCVideoSubtitleManagerImp uGCVideoSubtitleManagerImp, Function1 function1, DownloadBean downloadBean) {
        this.a = uGCVideoSubtitleManagerImp;
        this.b = function1;
        this.c = downloadBean;
    }

    public final Object invoke(Object object) {
        UGCVideoSubtitleManagerImp uGCVideoSubtitleManagerImp = this.a;
        Function1 function1 = this.b;
        DownloadBean downloadBean = this.c;
        boolean bl = (Boolean)object;
        return UGCVideoSubtitleManagerImp.g(uGCVideoSubtitleManagerImp, function1, downloadBean, bl);
    }
}

