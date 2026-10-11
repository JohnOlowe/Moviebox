package com.transsion.usercenter.profile;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

/* compiled from: source */
public final /* synthetic */ class m implements TabLayoutMediator.TabConfigurationStrategy {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ProfileFragment f69340a;

    public /* synthetic */ m(ProfileFragment profileFragment) {
        this.f69340a = profileFragment;
    }

    public final void onConfigureTab(TabLayout.Tab tab, int i11) {
        ProfileFragment.P0(this.f69340a, tab, i11);
    }
}
