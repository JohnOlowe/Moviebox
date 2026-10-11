package com.transsion.player.orplayer;

import com.aliyun.player.IPlayer;
import com.aliyun.player.bean.ErrorInfo;

/* compiled from: source */
public final /* synthetic */ class r implements IPlayer.OnErrorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w f57342a;

    public /* synthetic */ r(w wVar) {
        this.f57342a = wVar;
    }

    public final void onError(ErrorInfo errorInfo) {
        w.Q(this.f57342a, errorInfo);
    }
}
