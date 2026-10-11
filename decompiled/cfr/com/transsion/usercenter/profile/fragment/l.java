/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.fragment;

import com.transsion.publish.bean.PublishResult;
import com.transsion.usercenter.profile.fragment.UserProfileFragment;
import kotlin.jvm.functions.Function1;

public final class l
implements Function1 {
    public final /* synthetic */ UserProfileFragment a;

    public /* synthetic */ l(UserProfileFragment userProfileFragment) {
        this.a = userProfileFragment;
    }

    public final Object invoke(Object object) {
        UserProfileFragment userProfileFragment = this.a;
        object = (PublishResult)object;
        return UserProfileFragment.v0(userProfileFragment, (PublishResult)object);
    }
}

