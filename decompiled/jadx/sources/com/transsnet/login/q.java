package com.transsnet.login;

import com.transsnet.loginapi.bean.UserInfo;

/* compiled from: source */
public final /* synthetic */ class q implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r f72499a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ UserInfo f72500b;

    public /* synthetic */ q(r rVar, UserInfo userInfo) {
        this.f72499a = rVar;
        this.f72500b = userInfo;
    }

    public final void run() {
        r.U(this.f72499a, this.f72500b);
    }
}
