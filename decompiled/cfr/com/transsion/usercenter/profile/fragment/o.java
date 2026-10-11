/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.fragment;

import com.transsion.usercenter.profile.bean.BffUserProfileData;
import com.transsion.usercenter.profile.fragment.UserProfileFragment;
import kotlin.jvm.functions.Function1;

public final class o
implements Function1 {
    public final /* synthetic */ UserProfileFragment a;

    public /* synthetic */ o(UserProfileFragment userProfileFragment) {
        this.a = userProfileFragment;
    }

    public final Object invoke(Object object) {
        UserProfileFragment userProfileFragment = this.a;
        object = (BffUserProfileData)object;
        return UserProfileFragment.n0(userProfileFragment, (BffUserProfileData)object);
    }
}

