/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.fragment;

import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.transsion.usercenter.profile.fragment.UserProfileFragment;

public final class UserProfileFragment$b
extends FragmentStateAdapter {
    final /* synthetic */ UserProfileFragment a;

    UserProfileFragment$b(UserProfileFragment userProfileFragment) {
        this.a = userProfileFragment;
        super(userProfileFragment);
    }

    public Fragment createFragment(int n8) {
        Object object;
        if (n8 == 0) {
            int n9;
            object = UserProfileFragment.E0(this.a);
            n8 = object.size();
            if (n8 == (n9 = 1)) {
                object = UserProfileFragment.z0(this.a);
                if (object == null) {
                    object = this.a;
                    String string2 = UserProfileFragment.F0((UserProfileFragment)object);
                    object = UserProfileFragment.A0((UserProfileFragment)object, string2);
                }
            } else {
                object = this.a;
                String string3 = UserProfileFragment.F0((UserProfileFragment)object);
                object = UserProfileFragment.A0((UserProfileFragment)object, string3);
            }
        } else {
            object = UserProfileFragment.z0(this.a);
            if (object == null) {
                object = this.a;
                String string4 = UserProfileFragment.F0((UserProfileFragment)object);
                object = UserProfileFragment.A0((UserProfileFragment)object, string4);
            }
        }
        return object;
    }

    public int getItemCount() {
        return UserProfileFragment.E0(this.a).size();
    }
}

