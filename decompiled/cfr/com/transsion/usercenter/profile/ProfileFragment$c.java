/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.transsion.usercenter.profile.ProfileFragment;

public final class ProfileFragment$c
extends ViewPager2$OnPageChangeCallback {
    final /* synthetic */ ProfileFragment a;

    ProfileFragment$c(ProfileFragment profileFragment) {
        this.a = profileFragment;
    }

    public void onPageSelected(int n8) {
        super.onPageSelected(n8);
        ProfileFragment.y0(this.a, n8);
    }
}

