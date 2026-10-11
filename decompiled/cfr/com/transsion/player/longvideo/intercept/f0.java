/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import android.widget.TextView;
import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager;
import com.transsion.player.longvideo.intercept.PlaybackPremiumTipView;
import go.a;

public final class f0
implements Runnable {
    public final /* synthetic */ PlaybackPremiumTipView a;
    public final /* synthetic */ a b;
    public final /* synthetic */ TextView c;
    public final /* synthetic */ String d;
    public final /* synthetic */ PlaybackInterceptionManager e;

    public /* synthetic */ f0(PlaybackPremiumTipView playbackPremiumTipView, a a9, TextView textView, String string2, PlaybackInterceptionManager playbackInterceptionManager) {
        this.a = playbackPremiumTipView;
        this.b = a9;
        this.c = textView;
        this.d = string2;
        this.e = playbackInterceptionManager;
    }

    public final void run() {
        PlaybackPremiumTipView playbackPremiumTipView = this.a;
        a a9 = this.b;
        TextView textView = this.c;
        String string2 = this.d;
        PlaybackInterceptionManager playbackInterceptionManager = this.e;
        PlaybackPremiumTipView.e(playbackPremiumTipView, a9, textView, string2, playbackInterceptionManager);
    }
}

