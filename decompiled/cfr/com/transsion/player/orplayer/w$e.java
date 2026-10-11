/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.orplayer;

import com.aliyun.player.AliPlayer;
import com.transsion.player.orplayer.d;
import com.transsion.player.orplayer.w;

public final class w$e
implements d {
    final /* synthetic */ w a;

    w$e(w w8) {
        this.a = w8;
    }

    public boolean isMute() {
        boolean bl;
        AliPlayer aliPlayer = w.s(this.a);
        if (aliPlayer != null) {
            bl = aliPlayer.isMute();
        } else {
            bl = false;
            aliPlayer = null;
        }
        return bl;
    }

    public void pause() {
        AliPlayer aliPlayer = w.s(this.a);
        if (aliPlayer != null) {
            aliPlayer.pause();
        }
    }

    public void play() {
        AliPlayer aliPlayer = w.s(this.a);
        if (aliPlayer != null) {
            aliPlayer.start();
        }
    }

    public void setVolume(float f9) {
        AliPlayer aliPlayer = w.s(this.a);
        if (aliPlayer != null) {
            aliPlayer.setVolume(f9);
        }
    }
}

