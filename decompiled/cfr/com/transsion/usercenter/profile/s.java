/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import android.view.View;
import com.google.android.material.tabs.TabLayout$Tab;
import com.transsion.usercenter.profile.ProfileFragment;

public final class s
implements View.OnClickListener {
    public final /* synthetic */ TabLayout$Tab a;
    public final /* synthetic */ ProfileFragment b;

    public /* synthetic */ s(TabLayout$Tab tabLayout$Tab, ProfileFragment profileFragment) {
        this.a = tabLayout$Tab;
        this.b = profileFragment;
    }

    public final void onClick(View view) {
        TabLayout$Tab tabLayout$Tab = this.a;
        ProfileFragment profileFragment = this.b;
        ProfileFragment.a0(tabLayout$Tab, profileFragment, view);
    }
}

