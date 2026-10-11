/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.AppBarLayout$g;
import com.transsion.usercenter.profile.ProfileFragment;
import fw.m0;

public final class i
implements AppBarLayout$g {
    public final /* synthetic */ ProfileFragment a;
    public final /* synthetic */ m0 b;

    public /* synthetic */ i(ProfileFragment profileFragment, m0 m02) {
        this.a = profileFragment;
        this.b = m02;
    }

    public final void onOffsetChanged(AppBarLayout appBarLayout, int n8) {
        ProfileFragment profileFragment = this.a;
        m0 m02 = this.b;
        ProfileFragment.e0(profileFragment, m02, appBarLayout, n8);
    }
}

