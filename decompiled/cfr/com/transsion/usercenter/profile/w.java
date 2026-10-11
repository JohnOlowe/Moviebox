/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import com.transsion.usercenter.profile.ProfileFragment;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

public final class w
implements Function1 {
    public final /* synthetic */ ProfileFragment a;

    public /* synthetic */ w(ProfileFragment profileFragment) {
        this.a = profileFragment;
    }

    public final Object invoke(Object object) {
        ProfileFragment profileFragment = this.a;
        object = (Pair)object;
        return ProfileFragment.r0(profileFragment, (Pair)object);
    }
}

