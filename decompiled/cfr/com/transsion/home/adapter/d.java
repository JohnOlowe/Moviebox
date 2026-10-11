/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.BaseInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.core.content.b;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.i;
import com.tn.lib.view.GradientLinePagerIndicator;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.widget.CustomPagerTitleView;
import com.transsion.home.R$string;
import com.transsion.home.adapter.d$a;
import gl.j;
import j00.a;
import j00.c;
import kotlin.jvm.internal.Intrinsics;

public final class d
extends a {
    private final j b;

    public d(j j8) {
        this.b = j8;
    }

    public static final /* synthetic */ j h(d d9) {
        return d9.b;
    }

    public int a() {
        return 2;
    }

    public c b(Context context) {
        Intrinsics.h(context, "context");
        GradientLinePagerIndicator gradientLinePagerIndicator = new GradientLinePagerIndicator(context);
        gradientLinePagerIndicator.setMode(2);
        float f9 = i.e(3.0f);
        gradientLinePagerIndicator.setLineHeight(f9);
        f9 = i.e(24.0f);
        gradientLinePagerIndicator.setLineWidth(f9);
        f9 = i.e(1.5f);
        gradientLinePagerIndicator.setRoundRadius(f9);
        BaseInterpolator baseInterpolator = new AccelerateInterpolator();
        gradientLinePagerIndicator.setStartInterpolator(baseInterpolator);
        baseInterpolator = new DecelerateInterpolator(2.0f);
        gradientLinePagerIndicator.setEndInterpolator(baseInterpolator);
        int n8 = R$color.transparent;
        int n9 = androidx.core.content.b.getColor(context, n8);
        gradientLinePagerIndicator.setColors(n9, n9, n9);
        return gradientLinePagerIndicator;
    }

    public j00.d c(Context object, int n8) {
        Intrinsics.h(object, "context");
        float f9 = 10.0f;
        int n9 = a0.a(f9);
        int n10 = 17;
        CustomPagerTitleView customPagerTitleView = new CustomPagerTitleView((Context)object, n10, n9);
        if (n8 != 0) {
            n9 = 1;
            f9 = Float.MIN_VALUE;
            if (n8 != n9) {
                object = "default";
            } else {
                object = ((Context)object).getResources();
                n9 = R$string.music_tab_liked_music;
                object = ((Resources)object).getString(n9);
            }
        } else {
            object = ((Context)object).getResources();
            n9 = R$string.music_tab_discover;
            object = ((Resources)object).getString(n9);
        }
        customPagerTitleView.setText((CharSequence)object);
        customPagerTitleView.setTextSize(18.0f);
        object = new d$a(this, n8);
        customPagerTitleView.setOnClickListener((View.OnClickListener)object);
        return customPagerTitleView;
    }
}

