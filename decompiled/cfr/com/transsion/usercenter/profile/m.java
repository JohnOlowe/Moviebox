/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import com.google.android.material.tabs.TabLayout$Tab;
import com.google.android.material.tabs.TabLayoutMediator$TabConfigurationStrategy;
import com.transsion.usercenter.profile.ProfileFragment;

public final class m
implements TabLayoutMediator$TabConfigurationStrategy {
    public final /* synthetic */ ProfileFragment a;

    public /* synthetic */ m(ProfileFragment profileFragment) {
        this.a = profileFragment;
    }

    public final void onConfigureTab(TabLayout$Tab tabLayout$Tab, int n8) {
        ProfileFragment.l0(this.a, tabLayout$Tab, n8);
    }
}

