package com.transsion.room.fragment;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

/* compiled from: source */
public final /* synthetic */ class s implements TabLayoutMediator.TabConfigurationStrategy {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RoomDetailFragment f60443a;

    public /* synthetic */ s(RoomDetailFragment roomDetailFragment) {
        this.f60443a = roomDetailFragment;
    }

    public final void onConfigureTab(TabLayout.Tab tab, int i11) {
        RoomDetailFragment.O0(this.f60443a, tab, i11);
    }
}
