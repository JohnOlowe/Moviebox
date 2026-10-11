/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.base.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.b;
import com.blankj.utilcode.util.a0;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$drawable;
import com.transsion.shorttv.R$styleable;
import kotlin.jvm.internal.Intrinsics;

public final class CornerTextView
extends AppCompatTextView {
    public CornerTextView(Context context) {
        Intrinsics.h(context, "context");
        super(context);
        this.b(null);
    }

    public CornerTextView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        super(context, attributeSet);
        this.b(attributeSet);
    }

    public CornerTextView(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        super(context, attributeSet, n8);
        this.b(attributeSet);
    }

    private final void b(AttributeSet object) {
        Object object2 = this.getContext();
        int[] nArray = R$styleable.CornerTextView;
        object = ((Context)object2).obtainStyledAttributes((AttributeSet)object, nArray);
        object2 = "obtainStyledAttributes(...)";
        Intrinsics.g(object, (String)object2);
        int n8 = R$styleable.CornerTextView_rectangleShape;
        int n9 = 0;
        nArray = null;
        n8 = ((TypedArray)object).getBoolean(n8, false) ? 1 : 0;
        ((TypedArray)object).recycle();
        int n10 = 2;
        float f9 = 2.8E-45f;
        if (n8 != 0) {
            n8 = R$drawable.short_tv_bg_corner_tips_rectangle_2;
            this.setBackgroundResource(n8);
            object2 = this.getContext();
            n9 = R$color.short_tv_white_80;
            n8 = b.getColor((Context)object2, n9);
            this.setTextColor(n8);
            this.setTextSize(n10, 11.0f);
            f9 = 6.0f;
            n10 = a0.a(f9);
            float f10 = 2.0f;
            n8 = a0.a(f10);
            ((View)this).setPadding(n10, n8, n10, n8);
        } else {
            n8 = R$drawable.short_tv_bg_corner_tips_4;
            this.setBackgroundResource(n8);
            object2 = this.getContext();
            n9 = R$color.short_tv_text_01;
            n8 = b.getColor((Context)object2, n9);
            this.setTextColor(n8);
            float f11 = 12.0f;
            this.setTextSize(n10, f11);
            f9 = 4.0f;
            n10 = a0.a(f9);
            n8 = n10 / 2;
            ((View)this).setPadding(n10, n8, n10, n10);
        }
        this.setMaxLines(1);
    }

    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        int n8;
        if (charSequence != null && (n8 = charSequence.length()) != 0) {
            yr.b.e(this);
        } else {
            yr.b.c(this);
        }
        super.setText(charSequence, bufferType);
    }

    public final void setTextWithType(CharSequence charSequence, Integer n8) {
    }
}

