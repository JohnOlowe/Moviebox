/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import android.view.View;
import com.transsion.player.longvideo.intercept.PlaybackInterceptAdView;

public final class h
implements View.OnClickListener {
    public final /* synthetic */ PlaybackInterceptAdView a;

    public /* synthetic */ h(PlaybackInterceptAdView playbackInterceptAdView) {
        this.a = playbackInterceptAdView;
    }

    public final void onClick(View view) {
        PlaybackInterceptAdView.a(this.a, view);
    }
}

