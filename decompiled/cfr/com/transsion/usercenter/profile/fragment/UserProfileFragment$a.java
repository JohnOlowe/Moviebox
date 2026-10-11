/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.fragment;

import android.os.Bundle;
import com.transsion.usercenter.profile.fragment.UserProfileFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UserProfileFragment$a {
    private UserProfileFragment$a() {
    }

    public /* synthetic */ UserProfileFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final UserProfileFragment a(String string2, String string3) {
        String string4 = "fromOptId";
        Intrinsics.h(string3, string4);
        UserProfileFragment userProfileFragment = new UserProfileFragment();
        Bundle bundle = new Bundle();
        bundle.putString("userId", string2);
        bundle.putString(string4, string3);
        userProfileFragment.setArguments(bundle);
        return userProfileFragment;
    }
}

