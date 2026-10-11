/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.home;

import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.transsion.home.bean.AppTab;
import com.transsion.home.fragment.home.HomeFragment;

public final class HomeFragment$d
extends FragmentStateAdapter {
    final /* synthetic */ HomeFragment a;

    HomeFragment$d(HomeFragment homeFragment) {
        this.a = homeFragment;
        super(homeFragment);
    }

    public Fragment createFragment(int n8) {
        return HomeFragment.s0(this.a, n8);
    }

    public int getItemCount() {
        int n8;
        Object object = HomeFragment.r0(this.a);
        if (object != null && (object = ((AppTab)object).getHomeTabs()) != null) {
            n8 = object.size();
        } else {
            n8 = 0;
            object = null;
        }
        return n8;
    }
}

