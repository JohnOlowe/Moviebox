/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.activity;

import android.content.Context;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.BaseInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import androidx.core.content.b;
import com.tn.lib.view.GradientLinePagerIndicator;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.widget.CustomPagerTitleView;
import com.transsion.home.activity.MovieFilterActivity;
import com.transsion.home.activity.MovieFilterActivity$c$a;
import com.transsion.home.bean.HomeTabItem;
import j00.a;
import j00.c;
import j00.d;

public final class MovieFilterActivity$c
extends a {
    final /* synthetic */ MovieFilterActivity b;

    MovieFilterActivity$c(MovieFilterActivity movieFilterActivity) {
        this.b = movieFilterActivity;
    }

    public int a() {
        return MovieFilterActivity.g0(this.b).size();
    }

    public c b(Context object) {
        MovieFilterActivity movieFilterActivity = this.b;
        object = new GradientLinePagerIndicator(movieFilterActivity);
        movieFilterActivity = this.b;
        ((GradientLinePagerIndicator)object).setMode(2);
        float f9 = com.transsion.usercenter.setting.labelsfeedback.a.b(3);
        ((GradientLinePagerIndicator)object).setLineHeight(f9);
        f9 = com.transsion.usercenter.setting.labelsfeedback.a.b(24);
        ((GradientLinePagerIndicator)object).setLineWidth(f9);
        f9 = com.transsion.usercenter.setting.labelsfeedback.a.a(1.5f);
        ((GradientLinePagerIndicator)object).setRoundRadius(f9);
        BaseInterpolator baseInterpolator = new AccelerateInterpolator();
        ((GradientLinePagerIndicator)object).setStartInterpolator(baseInterpolator);
        baseInterpolator = new DecelerateInterpolator(2.0f);
        ((GradientLinePagerIndicator)object).setEndInterpolator(baseInterpolator);
        int n8 = R$color.white;
        int n9 = androidx.core.content.b.getColor(movieFilterActivity, n8);
        ((GradientLinePagerIndicator)object).setColors(n9, n9, n9);
        return object;
    }

    public d c(Context object, int n8) {
        MovieFilterActivity movieFilterActivity = this.b;
        int n9 = com.transsion.usercenter.setting.labelsfeedback.a.b(12);
        object = new CustomPagerTitleView((Context)movieFilterActivity, 17, n9);
        movieFilterActivity = this.b;
        Object object2 = ((HomeTabItem)MovieFilterActivity.g0(movieFilterActivity).get(n8)).getName();
        ((TextView)object).setText((CharSequence)object2);
        object2 = new MovieFilterActivity$c$a(movieFilterActivity, n8);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        return object;
    }
}

