/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui;

import com.transsion.player.longvideo.ui.LongVodPlayerView;
import com.transsion.player.longvideo.ui.dialog.a;
import go.b;
import ok.c;
import zx.e;

public final class LongVodPlayerView$i
implements e {
    final /* synthetic */ LongVodPlayerView a;
    final /* synthetic */ b b;

    LongVodPlayerView$i(LongVodPlayerView longVodPlayerView, b b9) {
        this.a = longVodPlayerView;
        this.b = b9;
    }

    public void a(boolean bl) {
        Object object;
        Object object2;
        if (bl) {
            object2 = LongVodPlayerView.access$getConfigViewModel(this.a);
            object = this.b;
            ((a)object2).c((b)object);
        }
        LongVodPlayerView.access$getPlayerControl$p(this.a).play();
        object2 = c.a;
        object = LongVodPlayerView.access$getClassTag(this.a);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(" --> onResolutionTipFailedFromDialog() --> \u7ee7\u7eed\u64ad\u653e");
        object = stringBuilder.toString();
        ((c)object2).a((String)object);
    }
}

