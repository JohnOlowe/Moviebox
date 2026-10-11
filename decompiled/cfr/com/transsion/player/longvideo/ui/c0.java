/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui;

import android.view.View;
import com.transsion.player.longvideo.ui.LongVodPlayerView;

public final class c0
implements View.OnClickListener {
    public final /* synthetic */ LongVodPlayerView a;

    public /* synthetic */ c0(LongVodPlayerView longVodPlayerView) {
        this.a = longVodPlayerView;
    }

    public final void onClick(View view) {
        LongVodPlayerView.G(this.a, view);
    }
}

