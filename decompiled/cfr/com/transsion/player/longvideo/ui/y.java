/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui;

import android.view.View;
import com.transsion.player.longvideo.ui.LongVodPlayerView;

public final class y
implements View.OnClickListener {
    public final /* synthetic */ LongVodPlayerView a;

    public /* synthetic */ y(LongVodPlayerView longVodPlayerView) {
        this.a = longVodPlayerView;
    }

    public final void onClick(View view) {
        LongVodPlayerView.n(this.a, view);
    }
}

