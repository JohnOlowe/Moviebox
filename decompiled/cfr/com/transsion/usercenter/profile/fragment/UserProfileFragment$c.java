/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.fragment;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import androidx.core.content.b;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.a0;
import com.tn.lib.widget.R$color;
import com.transsion.usercenter.profile.fragment.UserProfileFragment;
import com.transsion.usercenter.profile.fragment.p;
import com.transsion.usercenter.profile.widget.UserProfileTabTitleView;
import ik.a;
import j00.c;
import j00.d;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;

public final class UserProfileFragment$c
extends a {
    final /* synthetic */ UserProfileFragment b;
    final /* synthetic */ ViewPager2 c;

    UserProfileFragment$c(UserProfileFragment userProfileFragment, ViewPager2 viewPager2) {
        this.b = userProfileFragment;
        this.c = viewPager2;
    }

    public static /* synthetic */ void i(ViewPager2 viewPager2, int n8, View view) {
        UserProfileFragment$c.j(viewPager2, n8, view);
    }

    private static final void j(ViewPager2 viewPager2, int n8, View view) {
        viewPager2.setCurrentItem(n8, true);
    }

    public int a() {
        return UserProfileFragment.E0(this.b).size();
    }

    public c b(Context object) {
        Intrinsics.h(object, "context");
        LinePagerIndicator linePagerIndicator = new LinePagerIndicator((Context)object);
        linePagerIndicator.setMode(2);
        linePagerIndicator.setLineHeight(0.0f);
        Integer[] integerArray = new AccelerateInterpolator();
        linePagerIndicator.setStartInterpolator((Interpolator)integerArray);
        integerArray = new DecelerateInterpolator(2.0f);
        linePagerIndicator.setEndInterpolator((Interpolator)integerArray);
        int n8 = R$color.transparent;
        object = androidx.core.content.b.getColor((Context)object, n8);
        integerArray = new Integer[]{object};
        linePagerIndicator.setColors(integerArray);
        return linePagerIndicator;
    }

    public d c(Context object, int n8) {
        Intrinsics.h(object, "context");
        UserProfileTabTitleView userProfileTabTitleView = new UserProfileTabTitleView((Context)object);
        object = this.b;
        ViewPager2 viewPager2 = this.c;
        int n9 = ((Number)UserProfileFragment.E0((UserProfileFragment)object).get(n8)).intValue();
        userProfileTabTitleView.setTextById(n9);
        object = new p(viewPager2, n8);
        userProfileTabTitleView.setOnClickListener((View.OnClickListener)object);
        return userProfileTabTitleView;
    }

    public LinearLayout.LayoutParams h(Context object, int n8) {
        Intrinsics.h(object, "context");
        object = new LinearLayout.LayoutParams(-2, -1);
        n8 = a0.a(6.0f);
        ((ViewGroup.MarginLayoutParams)object).setMargins(n8, 0, n8, 0);
        return object;
    }
}

