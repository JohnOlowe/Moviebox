/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv;

import android.content.Context;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.core.content.b;
import androidx.fragment.app.Fragment;
import com.blankj.utilcode.util.i;
import com.tn.lib.view.GradientLinePagerIndicator;
import com.tn.lib.widget.R$color;
import com.transsion.postdetail.shorttv.ShortTVHomeFragment;
import com.transsion.postdetail.shorttv.ShortTVHomeFragment$b$a;
import com.transsion.postdetail.shorttv.widget.ShortTVTabTitleView;
import j00.a;
import j00.c;
import j00.d;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTVHomeFragment$b
extends a {
    final /* synthetic */ ShortTVHomeFragment b;

    ShortTVHomeFragment$b(ShortTVHomeFragment shortTVHomeFragment) {
        this.b = shortTVHomeFragment;
    }

    public int a() {
        return ShortTVHomeFragment.h0(this.b).length;
    }

    public c b(Context object) {
        Intrinsics.h(object, "context");
        Object object2 = this.b.requireContext();
        Intrinsics.g(object2, "requireContext(...)");
        object = new GradientLinePagerIndicator((Context)object2);
        object2 = this.b;
        ((GradientLinePagerIndicator)object).setMode(2);
        float f9 = i.e(3.0f);
        ((GradientLinePagerIndicator)object).setLineHeight(f9);
        f9 = i.e(24.0f);
        ((GradientLinePagerIndicator)object).setLineWidth(f9);
        f9 = i.e(1.5f);
        ((GradientLinePagerIndicator)object).setRoundRadius(f9);
        Object object3 = new AccelerateInterpolator();
        ((GradientLinePagerIndicator)object).setStartInterpolator((Interpolator)object3);
        object3 = new DecelerateInterpolator(2.0f);
        ((GradientLinePagerIndicator)object).setEndInterpolator((Interpolator)object3);
        object3 = ((Fragment)object2).requireContext();
        int n8 = R$color.brand_gradient_start;
        int n9 = androidx.core.content.b.getColor((Context)object3, n8);
        Context context = ((Fragment)object2).requireContext();
        int n10 = R$color.brand_gradient_center;
        n8 = androidx.core.content.b.getColor(context, n10);
        object2 = ((Fragment)object2).requireContext();
        n10 = R$color.brand_gradient_end;
        int n11 = androidx.core.content.b.getColor((Context)object2, n10);
        ((GradientLinePagerIndicator)object).setColors(n9, n8, n11);
        return object;
    }

    public d c(Context object, int n8) {
        Intrinsics.h(object, "context");
        ShortTVTabTitleView shortTVTabTitleView = new ShortTVTabTitleView((Context)object);
        object = this.b;
        int n9 = ShortTVHomeFragment.h0((ShortTVHomeFragment)object)[n8];
        shortTVTabTitleView.setTextById(n9);
        ShortTVHomeFragment$b$a shortTVHomeFragment$b$a = new ShortTVHomeFragment$b$a((ShortTVHomeFragment)object, n8);
        shortTVTabTitleView.setOnClickListener(shortTVHomeFragment$b$a);
        Integer n10 = n8;
        ShortTVHomeFragment.g0((ShortTVHomeFragment)object).put(n10, shortTVTabTitleView);
        return shortTVTabTitleView;
    }
}

