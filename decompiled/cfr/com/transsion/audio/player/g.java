/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.player;

import com.aliyun.player.IPlayer$OnVideoSizeChangedListener;
import com.transsion.audio.player.l;

public final class g
implements IPlayer$OnVideoSizeChangedListener {
    public final /* synthetic */ l a;

    public /* synthetic */ g(l l8) {
        this.a = l8;
    }

    public final void onVideoSizeChanged(int n8, int n9) {
        l.d(this.a, n8, n9);
    }
}

