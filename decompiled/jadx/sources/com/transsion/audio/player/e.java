package com.transsion.audio.player;

import com.aliyun.player.IPlayer;
import com.aliyun.player.bean.ErrorInfo;

/* compiled from: source */
public final /* synthetic */ class e implements IPlayer.OnErrorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l f52216a;

    public /* synthetic */ e(l lVar) {
        this.f52216a = lVar;
    }

    public final void onError(ErrorInfo errorInfo) {
        l.t(this.f52216a, errorInfo);
    }
}
