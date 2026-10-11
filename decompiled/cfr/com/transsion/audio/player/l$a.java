/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.player;

import com.aliyun.player.AliPlayer;
import com.transsion.audio.player.l;
import com.transsion.player.orplayer.d;

public final class l$a
implements d {
    final /* synthetic */ l a;

    l$a(l l8) {
        this.a = l8;
    }

    public boolean isMute() {
        boolean bl;
        AliPlayer aliPlayer = l.l(this.a);
        if (aliPlayer != null) {
            bl = aliPlayer.isMute();
        } else {
            bl = false;
            aliPlayer = null;
        }
        return bl;
    }

    public void pause() {
        AliPlayer aliPlayer = l.l(this.a);
        if (aliPlayer != null) {
            aliPlayer.pause();
        }
    }

    public void play() {
        AliPlayer aliPlayer = l.l(this.a);
        if (aliPlayer != null) {
            aliPlayer.start();
        }
    }

    public void setVolume(float f9) {
        AliPlayer aliPlayer = l.l(this.a);
        if (aliPlayer != null) {
            aliPlayer.setVolume(f9);
        }
    }
}

