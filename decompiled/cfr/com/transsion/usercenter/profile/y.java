/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import com.transsion.usercenter.profile.ProfileFragment;
import kotlin.jvm.functions.Function1;

public final class y
implements Function1 {
    public final /* synthetic */ ProfileFragment a;

    public /* synthetic */ y(ProfileFragment profileFragment) {
        this.a = profileFragment;
    }

    public final Object invoke(Object object) {
        ProfileFragment profileFragment = this.a;
        object = (Integer)object;
        return ProfileFragment.i0(profileFragment, (Integer)object);
    }
}

