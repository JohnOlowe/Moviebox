/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import androidx.core.content.b;
import com.tn.lib.widget.R$color;
import jg.a;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView;

public final class CustomPagerTitleView
extends ColorTransitionPagerTitleView {
    public static final int $stable = 8;
    private int c;
    private float d;

    public CustomPagerTitleView(Context context) {
        Intrinsics.h(context, "context");
        this(context, 17, 0);
    }

    public CustomPagerTitleView(Context object, int n8, int n9) {
        Intrinsics.h(object, "context");
        super((Context)object);
        this.d = 16.0f;
        int n10 = R$color.text_02;
        n10 = androidx.core.content.b.getColor((Context)object, n10);
        this.setNormalColor(n10);
        n10 = R$color.text_01;
        n10 = androidx.core.content.b.getColor((Context)object, n10);
        this.setSelectedColor(n10);
        this.setGravity(n8);
        TextPaint textPaint = this.getPaint();
        object = jg.a.a((Context)object);
        textPaint.setTypeface((Typeface)object);
        this.c = n9;
        ((View)this).setPadding(n9, 0, n9, 0);
    }

    public void onDeselected(int n8, int n9) {
        super.onDeselected(n8, n9);
        TextPaint textPaint = this.getPaint();
        Object object = this.getContext();
        Intrinsics.g(object, "getContext(...)");
        object = jg.a.d((Context)object);
        textPaint.setTypeface((Typeface)object);
        this.setTextSize(2, 14.0f);
        n8 = this.c;
        ((View)this).setPadding(n8, 0, n8, 0);
    }

    public void onSelected(int n8, int n9) {
        super.onSelected(n8, n9);
        TextPaint textPaint = this.getPaint();
        Object object = this.getContext();
        Intrinsics.g(object, "getContext(...)");
        object = jg.a.a((Context)object);
        textPaint.setTypeface((Typeface)object);
        float f9 = this.d;
        n9 = 2;
        this.setTextSize(n9, f9);
        n8 = this.c;
        int n10 = n8 + -2;
        ((View)this).setPadding(n10, 0, n8 -= n9, 0);
    }

    public final void setSelectTextSize(float f9) {
        this.d = f9;
    }
}

