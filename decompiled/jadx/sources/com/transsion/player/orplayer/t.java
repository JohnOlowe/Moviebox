package com.transsion.player.orplayer;

import com.aliyun.player.IPlayer;
import com.aliyun.player.bean.InfoBean;

/* compiled from: source */
public final /* synthetic */ class t implements IPlayer.OnInfoListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w f57344a;

    public /* synthetic */ t(w wVar) {
        this.f57344a = wVar;
    }

    public final void onInfo(InfoBean infoBean) {
        w.S(this.f57344a, infoBean);
    }
}
