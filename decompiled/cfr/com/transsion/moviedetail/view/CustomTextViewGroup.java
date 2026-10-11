/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.b;
import com.blankj.utilcode.util.a0;
import com.tn.lib.widget.R$color;
import com.transsion.moviedetail.R$styleable;
import jg.a;
import kotlin.jvm.internal.Intrinsics;

public final class CustomTextViewGroup
extends LinearLayout {
    private final AppCompatTextView a;
    private final View b;

    public CustomTextViewGroup(Context object, AttributeSet object2) {
        Intrinsics.h(object, "context");
        Intrinsics.h(object2, "attrs");
        super((Context)object, (AttributeSet)object2);
        this.setOrientation(0);
        View view = new View((Context)object);
        int n8 = a0.a(1.0f);
        Object object3 = new LinearLayout.LayoutParams(n8, -1);
        float f9 = 4.0f;
        int n9 = a0.a(f9);
        object3.setMarginStart(n9);
        n8 = a0.a(f9);
        object3.setMarginEnd(n8);
        f9 = 3.0f;
        object3.topMargin = n9 = a0.a(f9);
        object3.bottomMargin = n8 = a0.a(f9);
        view.setLayoutParams((ViewGroup.LayoutParams)object3);
        int n10 = R$color.white_20;
        n10 = androidx.core.content.b.getColor((Context)object, n10);
        view.setBackgroundColor(n10);
        this.b = view;
        this.addView(view);
        super((Context)object);
        n8 = -2;
        f9 = 0.0f / 0.0f;
        object3 = new LinearLayout.LayoutParams(n8, n8);
        view.setLayoutParams((ViewGroup.LayoutParams)object3);
        object3 = TextUtils.TruncateAt.END;
        ((TextView)view).setEllipsize((TextUtils.TruncateAt)((Object)object3));
        ((TextView)view).setIncludeFontPadding(false);
        ((TextView)view).setMaxLines(1);
        int n11 = R$color.white_60;
        n11 = androidx.core.content.b.getColor((Context)object, n11);
        ((TextView)view).setTextColor(n11);
        n11 = 0x41400000;
        float f10 = 12.0f;
        ((TextView)view).setTextSize(f10);
        Object object4 = jg.a.d((Context)object);
        ((TextView)view).setTypeface((Typeface)object4);
        this.a = view;
        this.addView(view);
        object4 = R$styleable.CustomTextViewGroup;
        object = ((Context)object).obtainStyledAttributes((AttributeSet)object2, (int[])object4);
        Intrinsics.g(object, "obtainStyledAttributes(...)");
        int n12 = R$styleable.CustomTextViewGroup_text;
        object2 = ((TypedArray)object).getString(n12);
        ((TypedArray)object).recycle();
        if (object2 == null) {
            object2 = "";
        }
        this.setText((String)object2);
        this.requestLayout();
    }

    public final void setText(String string2) {
        Intrinsics.h(string2, "text");
        AppCompatTextView appCompatTextView = this.a;
        appCompatTextView.setText(string2);
        int n8 = string2.length();
        if (n8 == 0) {
            n8 = 8;
        } else {
            n8 = 0;
            string2 = null;
        }
        this.a.setVisibility(n8);
        this.b.setVisibility(n8);
        this.requestLayout();
    }
}

