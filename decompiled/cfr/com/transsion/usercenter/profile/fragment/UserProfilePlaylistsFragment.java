/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.usercenter.profile.fragment.UserProfilePlaylistsFragment$a;
import fw.r0;
import kotlin.jvm.internal.Intrinsics;

public final class UserProfilePlaylistsFragment
extends BaseFragment {
    public static final UserProfilePlaylistsFragment$a a;

    static {
        UserProfilePlaylistsFragment$a userProfilePlaylistsFragment$a;
        a = userProfilePlaylistsFragment$a = new UserProfilePlaylistsFragment$a(null);
    }

    public r0 a0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = r0.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void initData(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
    }

    public void lazyLoadData() {
    }
}

