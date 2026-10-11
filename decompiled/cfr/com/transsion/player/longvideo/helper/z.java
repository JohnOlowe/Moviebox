/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.helper;

import com.transsion.player.longvideo.helper.LongVodSubtitleHelper;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class z
implements Function1 {
    public final /* synthetic */ LongVodSubtitleHelper a;

    public /* synthetic */ z(LongVodSubtitleHelper longVodSubtitleHelper) {
        this.a = longVodSubtitleHelper;
    }

    public final Object invoke(Object object) {
        LongVodSubtitleHelper longVodSubtitleHelper = this.a;
        object = (List)object;
        return LongVodSubtitleHelper.i(longVodSubtitleHelper, (List)object);
    }
}

