/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.player;

import com.aliyun.player.IPlayer$OnInfoListener;
import com.aliyun.player.bean.InfoBean;
import com.transsion.audio.player.l;

public final class i
implements IPlayer$OnInfoListener {
    public final /* synthetic */ l a;

    public /* synthetic */ i(l l8) {
        this.a = l8;
    }

    public final void onInfo(InfoBean infoBean) {
        l.i(this.a, infoBean);
    }
}

