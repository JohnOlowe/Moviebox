/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.home;

import ak.k;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.transsion.baselib.helper.a;
import com.transsion.edcation.CourseManager;
import com.transsion.home.bean.AppTab;
import com.transsion.home.bean.HomeTabItem;
import com.transsion.home.fragment.home.HomeFragment;
import com.transsion.home.fragment.home.s;
import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import gl.r;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;

public final class HomeFragment$c
extends ViewPager2$OnPageChangeCallback {
    final /* synthetic */ HomeFragment a;

    HomeFragment$c(HomeFragment homeFragment) {
        this.a = homeFragment;
    }

    public static /* synthetic */ void a(HomeFragment homeFragment, int n8) {
        HomeFragment$c.b(homeFragment, n8);
    }

    private static final void b(HomeFragment homeFragment, int n8) {
        Object object = (r)homeFragment.getMViewBinding();
        if (object != null && (object = ((r)object).k) != null) {
            ((MagicIndicator)object).onPageSelected(n8);
        }
        HomeFragment.w0(homeFragment, n8, false);
    }

    public void onPageScrollStateChanged(int n8) {
        super.onPageScrollStateChanged(n8);
        Object object = (r)this.a.getMViewBinding();
        if (object != null && (object = ((r)object).k) != null) {
            ((MagicIndicator)object).onPageScrollStateChanged(n8);
        }
    }

    public void onPageScrolled(int n8, float f9, int n9) {
        super.onPageScrolled(n8, f9, n9);
        Object object = (r)this.a.getMViewBinding();
        if (object != null && (object = ((r)object).k) != null) {
            ((MagicIndicator)object).onPageScrolled(n8, f9, n9);
        }
    }

    public void onPageSelected(int n8) {
        super.onPageSelected(n8);
        Object object = this.a;
        int n9 = HomeFragment.v0((HomeFragment)object);
        if (n9 == 0 && n8 >= 0 && (n9 = HomeFragment.u0((HomeFragment)(object = this.a))) != n8) {
            CharSequence charSequence;
            Object object2;
            Object object3;
            int n10;
            int n11;
            object = HomeFragment.r0(this.a);
            String string2 = null;
            if (object != null && (object = ((AppTab)object).getHomeTabs()) != null) {
                object = (HomeTabItem)object.get(n8);
            } else {
                n9 = 0;
                object = null;
            }
            if (object != null && (n11 = ((HomeTabItem)object).isOpenLandPage()) == (n10 = 1)) {
                object3 = this.a;
                HomeFragment.x0((HomeFragment)object3, n10 != 0);
                object = ((HomeTabItem)object).getUrl();
                k.h((String)object, null, n10, null);
            } else {
                HomeFragment.y0(this.a, n8);
                object = (r)this.a.getMViewBinding();
                if (object != null && (object = ((r)object).k) != null) {
                    object3 = this.a;
                    object2 = new s((HomeFragment)object3, n8);
                    ((View)object).post((Runnable)object2);
                }
            }
            object = HomeFragment.r0(this.a);
            if (object != null && (object = ((AppTab)object).getHomeTabs()) != null) {
                object = (HomeTabItem)object.get(n8);
            } else {
                n9 = 0;
                object = null;
            }
            object3 = com.transsion.baselib.helper.a.a;
            object2 = this.a.J0();
            if (object == null || (charSequence = ((HomeTabItem)object).getName()) == null) {
                charSequence = "";
            }
            ((a)object3).n((String)object2, (String)charSequence);
            HomeFragment.z0(this.a, n8);
            Object object4 = this.a;
            object3 = ((HomeFragment)object4).J0();
            n10 = 0;
            object2 = null;
            ((HomeFragment)object4).b1((String)object3, false);
            object4 = this.a;
            n8 = ((Fragment)object4).isAdded() ? 1 : 0;
            if (n8 != 0) {
                object4 = this.a.getChildFragmentManager();
                n11 = HomeFragment.u0(this.a);
                charSequence = new StringBuilder();
                String string3 = "f";
                ((StringBuilder)charSequence).append(string3);
                ((StringBuilder)charSequence).append(n11);
                object3 = ((StringBuilder)charSequence).toString();
                object4 = ((FragmentManager)object4).k0((String)object3);
                n11 = object4 instanceof BaseHomeSubFragment;
                if (n11 != 0) {
                    object4 = (BaseHomeSubFragment)object4;
                    ((BaseHomeSubFragment)object4).o0();
                } else {
                    object4 = this.a;
                    ((HomeFragment)object4).D0(false);
                }
            }
            if (object != null) {
                string2 = ((HomeTabItem)object).getTabCode();
            }
            if ((n8 = (int)(Intrinsics.c(string2, object4 = "Education") ? 1 : 0)) != 0 && (n8 = (int)(((Fragment)(object4 = this.a)).isAdded() ? 1 : 0)) != 0 && (n8 = (int)(((Fragment)(object4 = this.a)).isDetached() ? 1 : 0)) == 0 && (n8 = (int)(((Fragment)(object4 = this.a)).isRemoving() ? 1 : 0)) == 0) {
                object4 = CourseManager.a;
                object = this.a.requireActivity().getSupportFragmentManager();
                string2 = "getSupportFragmentManager(...)";
                Intrinsics.g(object, string2);
                ((CourseManager)object4).h((FragmentManager)object);
            }
            object4 = this.a;
            ((HomeFragment)object4).x1();
        }
    }
}

