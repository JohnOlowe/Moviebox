/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import android.view.View;
import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager;
import com.transsion.player.longvideo.intercept.PlaybackPremiumTipView;
import go.a;

public final class g0
implements View.OnClickListener {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ a c;
    public final /* synthetic */ PlaybackInterceptionManager d;

    public /* synthetic */ g0(String string2, String string3, a a9, PlaybackInterceptionManager playbackInterceptionManager) {
        this.a = string2;
        this.b = string3;
        this.c = a9;
        this.d = playbackInterceptionManager;
    }

    public final void onClick(View view) {
        String string2 = this.a;
        String string3 = this.b;
        a a9 = this.c;
        PlaybackInterceptionManager playbackInterceptionManager = this.d;
        PlaybackPremiumTipView.d(string2, string3, a9, playbackInterceptionManager, view);
    }
}

