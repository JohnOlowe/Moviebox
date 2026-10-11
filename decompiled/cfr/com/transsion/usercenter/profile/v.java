/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import com.transsion.usercenter.profile.ProfileFragment;
import com.transsion.usercenter.profile.bean.ProfileInfo;
import kotlin.jvm.functions.Function1;

public final class v
implements Function1 {
    public final /* synthetic */ ProfileFragment a;

    public /* synthetic */ v(ProfileFragment profileFragment) {
        this.a = profileFragment;
    }

    public final Object invoke(Object object) {
        ProfileFragment profileFragment = this.a;
        object = (ProfileInfo)object;
        return ProfileFragment.d0(profileFragment, (ProfileInfo)object);
    }
}

