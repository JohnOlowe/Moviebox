/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.helper;

import android.view.View;
import com.transsion.player.longvideo.helper.LongVodSubtitleHelper;
import kotlin.jvm.functions.Function2;

public final class f0
implements Function2 {
    public final /* synthetic */ LongVodSubtitleHelper a;

    public /* synthetic */ f0(LongVodSubtitleHelper longVodSubtitleHelper) {
        this.a = longVodSubtitleHelper;
    }

    public final Object invoke(Object object, Object object2) {
        LongVodSubtitleHelper longVodSubtitleHelper = this.a;
        object = (View)object;
        boolean bl = (Boolean)object2;
        return LongVodSubtitleHelper.j(longVodSubtitleHelper, (View)object, bl);
    }
}

