/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui;

import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import kotlin.jvm.functions.Function1;

public final class m0
implements Function1 {
    public final /* synthetic */ LongVodPlayerView a;

    public /* synthetic */ m0(LongVodPlayerView longVodPlayerView) {
        this.a = longVodPlayerView;
    }

    public final Object invoke(Object object) {
        LongVodPlayerView longVodPlayerView = this.a;
        object = (DubsInfo)object;
        return LongVodPlayerView.V(longVodPlayerView, (DubsInfo)object);
    }
}

