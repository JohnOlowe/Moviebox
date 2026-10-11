/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl;

import android.content.Context;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.BaseInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.core.content.b;
import com.blankj.utilcode.util.i;
import com.tn.lib.view.GradientLinePagerIndicator;
import com.tn.lib.widget.R$color;
import com.transsion.transfer.impl.TransferStatusActivity;
import com.transsion.transfer.impl.TransferStatusActivity$c$a;
import com.transsion.transfer.impl.view.TabTitleView;
import j00.a;
import j00.c;
import j00.d;
import kotlin.jvm.internal.Intrinsics;

public final class TransferStatusActivity$c
extends a {
    final /* synthetic */ TransferStatusActivity b;

    TransferStatusActivity$c(TransferStatusActivity transferStatusActivity) {
        this.b = transferStatusActivity;
    }

    public int a() {
        return TransferStatusActivity.E0(this.b).length;
    }

    public c b(Context context) {
        Intrinsics.h(context, "context");
        GradientLinePagerIndicator gradientLinePagerIndicator = new GradientLinePagerIndicator(context);
        gradientLinePagerIndicator.setMode(2);
        float f9 = i.e(3.0f);
        gradientLinePagerIndicator.setLineHeight(f9);
        f9 = i.e(24.0f);
        gradientLinePagerIndicator.setLineWidth(f9);
        f9 = 2.0f;
        float f10 = i.e(f9);
        gradientLinePagerIndicator.setRoundRadius(f10);
        BaseInterpolator baseInterpolator = new AccelerateInterpolator();
        gradientLinePagerIndicator.setStartInterpolator(baseInterpolator);
        baseInterpolator = new DecelerateInterpolator(f9);
        gradientLinePagerIndicator.setEndInterpolator(baseInterpolator);
        int n8 = R$color.main_gradient_start;
        n8 = androidx.core.content.b.getColor(context, n8);
        int n9 = R$color.main_gradient_center;
        n9 = androidx.core.content.b.getColor(context, n9);
        int n10 = R$color.main_gradient_end;
        int n11 = androidx.core.content.b.getColor(context, n10);
        gradientLinePagerIndicator.setColors(n8, n9, n11);
        return gradientLinePagerIndicator;
    }

    public d c(Context context, int n8) {
        Intrinsics.h(context, "context");
        TabTitleView tabTitleView = new TabTitleView(context);
        context = this.b;
        int n9 = TransferStatusActivity.E0((TransferStatusActivity)context)[n8];
        tabTitleView.setTextById(n9);
        TransferStatusActivity$c$a transferStatusActivity$c$a = new TransferStatusActivity$c$a((TransferStatusActivity)context, n8);
        tabTitleView.setOnClickListener(transferStatusActivity$c$a);
        return tabTitleView;
    }
}

