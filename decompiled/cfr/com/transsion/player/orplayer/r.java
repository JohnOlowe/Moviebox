/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.orplayer;

import com.aliyun.player.IPlayer$OnErrorListener;
import com.aliyun.player.bean.ErrorInfo;
import com.transsion.player.orplayer.w;

public final class r
implements IPlayer$OnErrorListener {
    public final /* synthetic */ w a;

    public /* synthetic */ r(w w8) {
        this.a = w8;
    }

    public final void onError(ErrorInfo errorInfo) {
        w.i(this.a, errorInfo);
    }
}

