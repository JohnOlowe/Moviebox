/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.hashtag;

import android.content.Context;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.core.content.b;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.i;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.widget.CustomPagerTitleView;
import com.transsion.home.fragment.hashtag.UGCHashTagFragment;
import com.transsion.home.fragment.hashtag.UGCHashTagFragment$c$a;
import j00.a;
import j00.c;
import j00.d;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;

public final class UGCHashTagFragment$c
extends a {
    final /* synthetic */ List b;
    final /* synthetic */ UGCHashTagFragment c;

    UGCHashTagFragment$c(List list2, UGCHashTagFragment uGCHashTagFragment) {
        this.b = list2;
        this.c = uGCHashTagFragment;
    }

    public int a() {
        return this.b.size();
    }

    public c b(Context object) {
        Intrinsics.h(object, "context");
        LinePagerIndicator linePagerIndicator = new LinePagerIndicator((Context)object);
        int n8 = 1;
        linePagerIndicator.setMode(n8);
        float f9 = 2.0f;
        float f10 = i.e(f9);
        linePagerIndicator.setLineHeight(f10);
        Object object2 = new AccelerateInterpolator();
        linePagerIndicator.setStartInterpolator((Interpolator)object2);
        object2 = new DecelerateInterpolator(f9);
        linePagerIndicator.setEndInterpolator((Interpolator)object2);
        int n9 = R$color.text_01;
        int n10 = androidx.core.content.b.getColor((Context)object, n9);
        Integer n11 = n10;
        object2 = n10;
        object = n10;
        Integer[] integerArray = new Integer[3];
        integerArray[0] = n11;
        integerArray[n8] = object2;
        integerArray[2] = object;
        linePagerIndicator.setColors(integerArray);
        return linePagerIndicator;
    }

    public d c(Context object, int n8) {
        Intrinsics.h(object, "context");
        int n9 = a0.a(10.0f);
        CustomPagerTitleView customPagerTitleView = new CustomPagerTitleView((Context)object, 17, n9);
        object = this.b;
        UGCHashTagFragment uGCHashTagFragment = this.c;
        object = (CharSequence)object.get(n8);
        customPagerTitleView.setText((CharSequence)object);
        customPagerTitleView.setTextSize(16.0f);
        object = new UGCHashTagFragment$c$a(uGCHashTagFragment, n8);
        customPagerTitleView.setOnClickListener((View.OnClickListener)object);
        return customPagerTitleView;
    }
}

