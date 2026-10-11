/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui;

import com.transsion.player.longvideo.ui.LongVodPlayerView;
import com.transsion.player.orplayer.e;
import com.transsion.postdetail.layer.local.c0;
import ko.l0;

public final class LongVodPlayerView$c
implements e {
    final /* synthetic */ LongVodPlayerView a;

    LongVodPlayerView$c(LongVodPlayerView longVodPlayerView) {
        this.a = longVodPlayerView;
    }

    public void a(Double object, long l8, long l9, Double d9) {
        Object object2 = l0.a;
        boolean bl = ((l0)object2).i();
        Object object3 = new StringBuilder();
        Object object4 = "onBandwidthRedundancyRate LongVodView:isBandwidthRedundancyRateOn:";
        ((StringBuilder)object3).append((String)object4);
        ((StringBuilder)object3).append(bl);
        if (bl) {
            object2 = this.a;
            object3 = LongVodPlayerView.access$getVideoDot$p((LongVodPlayerView)object2);
            if (object3 != null) {
                object4 = object;
                ((c0)object3).h((Double)object, l8, l9, d9);
            }
            object2 = new StringBuilder();
            object3 = "onBandwidthRedundancyRate LongVodView: redundancyRate:";
            ((StringBuilder)object2).append((String)object3);
            ((StringBuilder)object2).append(object);
            ((StringBuilder)object2).append("\uff0ctotalDownloadBytesAll : ");
            ((StringBuilder)object2).append(l8);
            ((StringBuilder)object2).append("\uff0cconsumed:");
            ((StringBuilder)object2).append(l9);
            object = ",poolPercent:";
            ((StringBuilder)object2).append((String)object);
            ((StringBuilder)object2).append(d9);
        }
    }
}

