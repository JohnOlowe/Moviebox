/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import com.transsion.usercenter.profile.ProfileFragment;
import com.transsnet.loginapi.bean.UserInfo;
import kotlin.jvm.functions.Function0;

public final class o
implements Function0 {
    public final /* synthetic */ ProfileFragment a;
    public final /* synthetic */ UserInfo b;

    public /* synthetic */ o(ProfileFragment profileFragment, UserInfo userInfo) {
        this.a = profileFragment;
        this.b = userInfo;
    }

    public final Object invoke() {
        ProfileFragment profileFragment = this.a;
        UserInfo userInfo = this.b;
        return ProfileFragment.q0(profileFragment, userInfo);
    }
}

