/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.player;

import com.aliyun.player.IPlayer$OnRenderingStartListener;
import com.transsion.audio.player.l;

public final class h
implements IPlayer$OnRenderingStartListener {
    public final /* synthetic */ l a;

    public /* synthetic */ h(l l8) {
        this.a = l8;
    }

    public final void onRenderingStart() {
        l.c(this.a);
    }
}

