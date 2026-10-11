/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.orplayer;

import com.aliyun.player.IPlayer$OnSeekCompleteListener;
import com.transsion.player.orplayer.w;

public final class v
implements IPlayer$OnSeekCompleteListener {
    public final /* synthetic */ w a;

    public /* synthetic */ v(w w8) {
        this.a = w8;
    }

    public final void onSeekComplete() {
        w.k(this.a);
    }
}

