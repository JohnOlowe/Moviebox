/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import android.view.View;
import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager;
import com.transsion.player.longvideo.intercept.PlaybackPremiumTipView;

public final class e0
implements View.OnClickListener {
    public final /* synthetic */ String a;
    public final /* synthetic */ PlaybackPremiumTipView b;
    public final /* synthetic */ String c;
    public final /* synthetic */ PlaybackInterceptionManager d;

    public /* synthetic */ e0(String string2, PlaybackPremiumTipView playbackPremiumTipView, String string3, PlaybackInterceptionManager playbackInterceptionManager) {
        this.a = string2;
        this.b = playbackPremiumTipView;
        this.c = string3;
        this.d = playbackInterceptionManager;
    }

    public final void onClick(View view) {
        String string2 = this.a;
        PlaybackPremiumTipView playbackPremiumTipView = this.b;
        String string3 = this.c;
        PlaybackInterceptionManager playbackInterceptionManager = this.d;
        PlaybackPremiumTipView.c(string2, playbackPremiumTipView, string3, playbackInterceptionManager, view);
    }
}

