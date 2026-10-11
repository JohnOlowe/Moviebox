package com.transsion.audio.player;

import com.aliyun.player.IPlayer;
import com.aliyun.player.bean.InfoBean;

/* compiled from: source */
public final /* synthetic */ class i implements IPlayer.OnInfoListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l f52220a;

    public /* synthetic */ i(l lVar) {
        this.f52220a = lVar;
    }

    public final void onInfo(InfoBean infoBean) {
        l.x(this.f52220a, infoBean);
    }
}
