/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.player;

import com.aliyun.player.IPlayer$OnStateChangedListener;
import com.transsion.audio.player.l;

public final class k
implements IPlayer$OnStateChangedListener {
    public final /* synthetic */ l a;

    public /* synthetic */ k(l l8) {
        this.a = l8;
    }

    public final void onStateChanged(int n8) {
        l.e(this.a, n8);
    }
}

