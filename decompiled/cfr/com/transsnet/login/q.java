/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login;

import com.transsnet.login.r;
import com.transsnet.loginapi.bean.UserInfo;

public final class q
implements Runnable {
    public final /* synthetic */ r a;
    public final /* synthetic */ UserInfo b;

    public /* synthetic */ q(r r8, UserInfo userInfo) {
        this.a = r8;
        this.b = userInfo;
    }

    public final void run() {
        r r8 = this.a;
        UserInfo userInfo = this.b;
        r.u(r8, userInfo);
    }
}

