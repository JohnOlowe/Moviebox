/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.fragment;

import com.transsion.ugcvideodetail.api.bean.UGCVideoList;
import com.transsion.usercenter.profile.fragment.UserProfileVideoFragment;
import kotlin.jvm.functions.Function1;

public final class z
implements Function1 {
    public final /* synthetic */ UserProfileVideoFragment a;

    public /* synthetic */ z(UserProfileVideoFragment userProfileVideoFragment) {
        this.a = userProfileVideoFragment;
    }

    public final Object invoke(Object object) {
        UserProfileVideoFragment userProfileVideoFragment = this.a;
        object = (UGCVideoList)object;
        return UserProfileVideoFragment.e0(userProfileVideoFragment, (UGCVideoList)object);
    }
}

