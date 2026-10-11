/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.player;

import com.aliyun.player.IPlayer$OnErrorListener;
import com.aliyun.player.bean.ErrorInfo;
import com.transsion.audio.player.l;

public final class e
implements IPlayer$OnErrorListener {
    public final /* synthetic */ l a;

    public /* synthetic */ e(l l8) {
        this.a = l8;
    }

    public final void onError(ErrorInfo errorInfo) {
        l.h(this.a, errorInfo);
    }
}

