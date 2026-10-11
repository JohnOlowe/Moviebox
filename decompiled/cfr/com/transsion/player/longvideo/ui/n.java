/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui;

import android.view.View;
import com.transsion.player.longvideo.ui.LongVodPlayerView;

public final class n
implements View.OnClickListener {
    public final /* synthetic */ LongVodPlayerView a;

    public /* synthetic */ n(LongVodPlayerView longVodPlayerView) {
        this.a = longVodPlayerView;
    }

    public final void onClick(View view) {
        LongVodPlayerView.M(this.a, view);
    }
}

