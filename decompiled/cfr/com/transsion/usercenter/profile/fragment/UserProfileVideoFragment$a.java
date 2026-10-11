/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.fragment;

import android.os.Bundle;
import com.transsion.usercenter.profile.fragment.UserProfileVideoFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class UserProfileVideoFragment$a {
    private UserProfileVideoFragment$a() {
    }

    public /* synthetic */ UserProfileVideoFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final UserProfileVideoFragment a(String string2) {
        UserProfileVideoFragment userProfileVideoFragment = new UserProfileVideoFragment();
        Bundle bundle = new Bundle();
        bundle.putString("userId", string2);
        userProfileVideoFragment.setArguments(bundle);
        return userProfileVideoFragment;
    }
}

