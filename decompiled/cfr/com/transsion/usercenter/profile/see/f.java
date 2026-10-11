/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.see;

import com.transsion.usercenter.profile.see.ProfileSeeListFragment;
import com.transsion.usercenter.profile.see.bean.ProfileSeeMultiItemData;
import kotlin.jvm.functions.Function1;

public final class f
implements Function1 {
    public final /* synthetic */ ProfileSeeListFragment a;

    public /* synthetic */ f(ProfileSeeListFragment profileSeeListFragment) {
        this.a = profileSeeListFragment;
    }

    public final Object invoke(Object object) {
        ProfileSeeListFragment profileSeeListFragment = this.a;
        object = (ProfileSeeMultiItemData)object;
        return ProfileSeeListFragment.R0(profileSeeListFragment, (ProfileSeeMultiItemData)object);
    }
}

