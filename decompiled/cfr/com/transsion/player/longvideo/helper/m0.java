/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.helper;

import com.transsion.player.longvideo.helper.LongVodSubtitleHelper;
import kotlin.jvm.functions.Function3;

public final class m0
implements Function3 {
    public final /* synthetic */ LongVodSubtitleHelper a;

    public /* synthetic */ m0(LongVodSubtitleHelper longVodSubtitleHelper) {
        this.a = longVodSubtitleHelper;
    }

    public final Object invoke(Object object, Object object2, Object object3) {
        LongVodSubtitleHelper longVodSubtitleHelper = this.a;
        object = (String)object;
        object2 = (String)object2;
        int n8 = (Integer)object3;
        return LongVodSubtitleHelper.c(longVodSubtitleHelper, (String)object, (String)object2, n8);
    }
}

