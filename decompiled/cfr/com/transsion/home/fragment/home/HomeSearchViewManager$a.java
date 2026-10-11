/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.home;

import android.content.Context;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.core.content.b;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.i;
import com.tn.lib.view.GradientLinePagerIndicator;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.widget.CustomPagerTitleView;
import com.transsion.home.bean.AppTab;
import com.transsion.home.bean.HomeTabItem;
import com.transsion.home.fragment.home.HomeSearchViewManager;
import com.transsion.home.fragment.home.HomeSearchViewManager$a$a;
import com.transsion.home.fragment.home.HomeSearchViewManager$a$b;
import com.transsion.home.view.CustomTabAdView;
import j00.a;
import j00.c;
import j00.d;
import kotlin.jvm.internal.Intrinsics;

final class HomeSearchViewManager$a
extends a {
    private AppTab b;
    final /* synthetic */ HomeSearchViewManager c;

    public HomeSearchViewManager$a(HomeSearchViewManager homeSearchViewManager, AppTab appTab) {
        this.c = homeSearchViewManager;
        this.b = appTab;
    }

    public int a() {
        Object object = this.b;
        int n8 = object != null && (object = ((AppTab)object).getHomeTabs()) != null ? object.size() : 1;
        return n8;
    }

    public c b(Context context) {
        Object object = "context";
        Intrinsics.h(context, (String)object);
        Context context2 = HomeSearchViewManager.j(this.c);
        if (context2 == null) {
            Intrinsics.z((String)object);
            context2 = null;
        }
        GradientLinePagerIndicator gradientLinePagerIndicator = new GradientLinePagerIndicator(context2);
        gradientLinePagerIndicator.setMode(2);
        float f9 = i.e(3.0f);
        gradientLinePagerIndicator.setLineHeight(f9);
        f9 = i.e(24.0f);
        gradientLinePagerIndicator.setLineWidth(f9);
        f9 = i.e(1.5f);
        gradientLinePagerIndicator.setRoundRadius(f9);
        object = new AccelerateInterpolator();
        gradientLinePagerIndicator.setStartInterpolator((Interpolator)object);
        object = new DecelerateInterpolator(2.0f);
        gradientLinePagerIndicator.setEndInterpolator((Interpolator)object);
        int n8 = R$color.transparent;
        int n9 = androidx.core.content.b.getColor(context, n8);
        gradientLinePagerIndicator.setColors(n9, n9, n9);
        return gradientLinePagerIndicator;
    }

    public d c(Context object, int n8) {
        float f9;
        int n9;
        object = this.b;
        Object object2 = null;
        if (object != null && (object = ((AppTab)object).getHomeTabs()) != null && (object = (HomeTabItem)object.get(n8)) != null) {
            object = ((HomeTabItem)object).getNameImage();
        } else {
            n9 = 0;
            object = null;
            f9 = 0.0f;
        }
        Object object3 = "context";
        if (object != null) {
            Object object4 = HomeSearchViewManager.j(this.c);
            if (object4 == null) {
                Intrinsics.z((String)object3);
                object4 = null;
            }
            object = new CustomTabAdView((Context)object4);
            object3 = this.c;
            object4 = new HomeSearchViewManager$a$a((HomeSearchViewManager)object3, n8);
            ((View)object).setOnClickListener((View.OnClickListener)object4);
            object3 = this.b;
            if (object3 != null && (object3 = ((AppTab)object3).getHomeTabs()) != null) {
                Object e9 = object3.get(n8);
                object2 = e9;
                object2 = (HomeTabItem)e9;
            }
            ((CustomTabAdView)object).showData((HomeTabItem)object2);
            return object;
        }
        f9 = 10.0f;
        n9 = a0.a(f9);
        Context context = HomeSearchViewManager.j(this.c);
        if (context == null) {
            Intrinsics.z((String)object3);
            context = null;
        }
        int n10 = 17;
        CustomPagerTitleView customPagerTitleView = new CustomPagerTitleView(context, n10, n9);
        object = this.c;
        object3 = this.b;
        if (object3 != null && (object3 = ((AppTab)object3).getHomeTabs()) != null && (object3 = (HomeTabItem)object3.get(n8)) != null) {
            object2 = ((HomeTabItem)object3).getName();
        }
        customPagerTitleView.setText((CharSequence)object2);
        customPagerTitleView.setTextSize(16.0f);
        object2 = new HomeSearchViewManager$a$b((HomeSearchViewManager)object, n8);
        customPagerTitleView.setOnClickListener((View.OnClickListener)object2);
        return customPagerTitleView;
    }

    public final void h(AppTab appTab) {
        this.b = appTab;
        this.e();
    }
}

