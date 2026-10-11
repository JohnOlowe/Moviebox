/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.transsion.baseui.fragment.EmptyFragment;
import com.transsion.room.fragment.RoomBaseFragment;

public final class RoomBaseFragment$c
extends FragmentStateAdapter {
    final /* synthetic */ RoomBaseFragment a;

    RoomBaseFragment$c(RoomBaseFragment roomBaseFragment) {
        this.a = roomBaseFragment;
        super(roomBaseFragment);
    }

    public Fragment createFragment(int n8) {
        RoomBaseFragment roomBaseFragment = this.a;
        Fragment fragment = roomBaseFragment.m0(n8);
        if (fragment == null) {
            fragment = new EmptyFragment();
        }
        return fragment;
    }

    public int getItemCount() {
        return this.a.y0().size();
    }
}

