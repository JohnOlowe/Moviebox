/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.player;

import com.aliyun.player.IPlayer$OnPreparedListener;
import com.transsion.audio.player.l;

public final class f
implements IPlayer$OnPreparedListener {
    public final /* synthetic */ l a;

    public /* synthetic */ f(l l8) {
        this.a = l8;
    }

    public final void onPrepared() {
        l.j(this.a);
    }
}

