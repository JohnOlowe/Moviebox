/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import android.os.Bundle;
import com.transsion.usercenter.profile.ProfileFragment;
import com.transsnet.loginapi.bean.UserInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class ProfileFragment$a {
    private ProfileFragment$a() {
    }

    public /* synthetic */ ProfileFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final ProfileFragment a(String string2, UserInfo userInfo) {
        ProfileFragment profileFragment = new ProfileFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("userInfo", userInfo);
        bundle.putString("userId", string2);
        profileFragment.setArguments(bundle);
        return profileFragment;
    }
}

