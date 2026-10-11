/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.see;

import com.transsion.usercenter.profile.see.ProfileSeeListFragment;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

public final class b
implements Function1 {
    public final /* synthetic */ ProfileSeeListFragment a;

    public /* synthetic */ b(ProfileSeeListFragment profileSeeListFragment) {
        this.a = profileSeeListFragment;
    }

    public final Object invoke(Object object) {
        ProfileSeeListFragment profileSeeListFragment = this.a;
        object = (Pair)object;
        return ProfileSeeListFragment.P0(profileSeeListFragment, (Pair)object);
    }
}

