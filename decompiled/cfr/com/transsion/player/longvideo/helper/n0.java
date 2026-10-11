/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.helper;

import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsion.player.longvideo.helper.LongVodSubtitleHelper;
import kotlin.jvm.functions.Function1;

public final class n0
implements Function1 {
    public final /* synthetic */ LongVodSubtitleHelper a;

    public /* synthetic */ n0(LongVodSubtitleHelper longVodSubtitleHelper) {
        this.a = longVodSubtitleHelper;
    }

    public final Object invoke(Object object) {
        LongVodSubtitleHelper longVodSubtitleHelper = this.a;
        object = (DubsInfo)object;
        return LongVodSubtitleHelper.f(longVodSubtitleHelper, (DubsInfo)object);
    }
}

