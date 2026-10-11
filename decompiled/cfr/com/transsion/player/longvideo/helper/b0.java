/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.helper;

import com.transsion.player.longvideo.helper.LongVodSubtitleHelper;
import kotlin.jvm.functions.Function2;

public final class b0
implements Function2 {
    public final /* synthetic */ LongVodSubtitleHelper a;

    public /* synthetic */ b0(LongVodSubtitleHelper longVodSubtitleHelper) {
        this.a = longVodSubtitleHelper;
    }

    public final Object invoke(Object object, Object object2) {
        LongVodSubtitleHelper longVodSubtitleHelper = this.a;
        object = (String)object;
        object2 = (String)object2;
        return LongVodSubtitleHelper.g(longVodSubtitleHelper, (String)object, (String)object2);
    }
}

