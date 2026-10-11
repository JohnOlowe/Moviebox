/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import android.view.View;
import com.transsion.player.longvideo.intercept.PlaybackInterceptAdView;

public final class g
implements View.OnClickListener {
    public final /* synthetic */ PlaybackInterceptAdView a;

    public /* synthetic */ g(PlaybackInterceptAdView playbackInterceptAdView) {
        this.a = playbackInterceptAdView;
    }

    public final void onClick(View view) {
        PlaybackInterceptAdView.d(this.a, view);
    }
}

