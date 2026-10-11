/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.orplayer;

import com.aliyun.player.IPlayer$OnInfoListener;
import com.aliyun.player.bean.InfoBean;
import com.transsion.player.orplayer.w;

public final class t
implements IPlayer$OnInfoListener {
    public final /* synthetic */ w a;

    public /* synthetic */ t(w w8) {
        this.a = w8;
    }

    public final void onInfo(InfoBean infoBean) {
        w.q(this.a, infoBean);
    }
}

