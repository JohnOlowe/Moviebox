/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login;

import com.transsnet.login.LoginLikeActivity;
import com.transsnet.loginapi.bean.UserInfo;
import kotlin.jvm.functions.Function1;

public final class k
implements Function1 {
    public final /* synthetic */ LoginLikeActivity a;

    public /* synthetic */ k(LoginLikeActivity loginLikeActivity) {
        this.a = loginLikeActivity;
    }

    public final Object invoke(Object object) {
        LoginLikeActivity loginLikeActivity = this.a;
        object = (UserInfo)object;
        return LoginLikeActivity.f0(loginLikeActivity, (UserInfo)object);
    }
}

