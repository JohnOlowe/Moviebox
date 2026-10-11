/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.orplayer;

import com.aliyun.player.IPlayer$OnVideoSizeChangedListener;
import com.transsion.player.orplayer.w;

public final class q
implements IPlayer$OnVideoSizeChangedListener {
    public final /* synthetic */ w a;

    public /* synthetic */ q(w w8) {
        this.a = w8;
    }

    public final void onVideoSizeChanged(int n8, int n9) {
        w.f(this.a, n8, n9);
    }
}

