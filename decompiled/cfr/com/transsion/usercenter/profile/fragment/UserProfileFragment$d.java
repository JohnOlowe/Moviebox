/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.fragment;

import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.transsion.usercenter.profile.fragment.UserProfileFragment;
import hj.b;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;

public final class UserProfileFragment$d
extends ViewPager2$OnPageChangeCallback {
    final /* synthetic */ MagicIndicator a;
    final /* synthetic */ UserProfileFragment b;

    UserProfileFragment$d(MagicIndicator magicIndicator, UserProfileFragment userProfileFragment) {
        this.a = magicIndicator;
        this.b = userProfileFragment;
    }

    public void onPageScrollStateChanged(int n8) {
        super.onPageScrollStateChanged(n8);
        MagicIndicator magicIndicator = this.a;
        if (magicIndicator != null) {
            magicIndicator.onPageScrollStateChanged(n8);
        }
    }

    public void onPageScrolled(int n8, float f9, int n9) {
        super.onPageScrolled(n8, f9, n9);
        MagicIndicator magicIndicator = this.a;
        if (magicIndicator != null) {
            magicIndicator.onPageScrolled(n8, f9, n9);
        }
    }

    public void onPageSelected(int n8) {
        int n9;
        super.onPageSelected(n8);
        Object object = this.a;
        if (object != null) {
            ((MagicIndicator)object).onPageSelected(n8);
        }
        if (n8 < (n9 = (object = UserProfileFragment.E0(this.b)).size())) {
            object = this.b;
            Object object2 = UserProfileFragment.E0((UserProfileFragment)object);
            n8 = ((Number)object2.get(n8)).intValue();
            String string2 = ((Fragment)object).getString(n8);
            Intrinsics.g(string2, "getString(...)");
            object = this.b.getLogViewConfig();
            if (object != null && (object = ((b)object).g()) != null) {
                object2 = "page_tab_name";
                string2 = ((HashMap)object).put(object2, string2);
            }
        }
    }
}

