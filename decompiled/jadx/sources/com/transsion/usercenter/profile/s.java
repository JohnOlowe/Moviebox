package com.transsion.usercenter.profile;

import android.view.View;
import com.google.android.material.tabs.TabLayout;

/* compiled from: source */
public final /* synthetic */ class s implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TabLayout.Tab f69366a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ProfileFragment f69367b;

    public /* synthetic */ s(TabLayout.Tab tab, ProfileFragment profileFragment) {
        this.f69366a = tab;
        this.f69367b = profileFragment;
    }

    public final void onClick(View view) {
        ProfileFragment.Q0(this.f69366a, this.f69367b, view);
    }
}
