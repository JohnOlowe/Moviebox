/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import com.transsion.usercenter.profile.ProfileFragment;
import com.transsion.usercenter.profile.bean.ProfileEntranceInfo;
import kotlin.jvm.functions.Function1;

public final class x
implements Function1 {
    public final /* synthetic */ ProfileFragment a;

    public /* synthetic */ x(ProfileFragment profileFragment) {
        this.a = profileFragment;
    }

    public final Object invoke(Object object) {
        ProfileFragment profileFragment = this.a;
        object = (ProfileEntranceInfo)object;
        return ProfileFragment.j0(profileFragment, (ProfileEntranceInfo)object);
    }
}

