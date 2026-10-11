/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.helper;

import com.transsion.player.longvideo.helper.LongVodSubtitleHelper;
import kotlin.jvm.functions.Function1;

public final class d0
implements Function1 {
    public final /* synthetic */ LongVodSubtitleHelper a;

    public /* synthetic */ d0(LongVodSubtitleHelper longVodSubtitleHelper) {
        this.a = longVodSubtitleHelper;
    }

    public final Object invoke(Object object) {
        LongVodSubtitleHelper longVodSubtitleHelper = this.a;
        boolean bl = (Boolean)object;
        return LongVodSubtitleHelper.p(longVodSubtitleHelper, bl);
    }
}

