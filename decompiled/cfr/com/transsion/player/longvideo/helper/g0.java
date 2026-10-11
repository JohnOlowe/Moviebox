/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.helper;

import android.view.View;
import com.transsion.player.longvideo.helper.LongVodSubtitleHelper;
import kotlin.jvm.functions.Function1;

public final class g0
implements Function1 {
    public final /* synthetic */ LongVodSubtitleHelper a;

    public /* synthetic */ g0(LongVodSubtitleHelper longVodSubtitleHelper) {
        this.a = longVodSubtitleHelper;
    }

    public final Object invoke(Object object) {
        LongVodSubtitleHelper longVodSubtitleHelper = this.a;
        object = (View)object;
        return LongVodSubtitleHelper.e(longVodSubtitleHelper, (View)object);
    }
}

