/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui;

import com.transsion.player.longvideo.ui.LongVodPlayerView;
import go.b;

public final class p0
implements Runnable {
    public final /* synthetic */ LongVodPlayerView a;
    public final /* synthetic */ b b;

    public /* synthetic */ p0(LongVodPlayerView longVodPlayerView, b b9) {
        this.a = longVodPlayerView;
        this.b = b9;
    }

    public final void run() {
        LongVodPlayerView longVodPlayerView = this.a;
        b b9 = this.b;
        LongVodPlayerView.z(longVodPlayerView, b9);
    }
}

