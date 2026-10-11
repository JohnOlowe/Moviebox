/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import com.google.android.material.tabs.TabLayout$Tab;
import com.google.android.material.tabs.TabLayoutMediator$TabConfigurationStrategy;
import com.transsion.room.fragment.RoomDetailFragment;

public final class s
implements TabLayoutMediator$TabConfigurationStrategy {
    public final /* synthetic */ RoomDetailFragment a;

    public /* synthetic */ s(RoomDetailFragment roomDetailFragment) {
        this.a = roomDetailFragment;
    }

    public final void onConfigureTab(TabLayout$Tab tabLayout$Tab, int n8) {
        RoomDetailFragment.w0(this.a, tabLayout$Tab, n8);
    }
}

