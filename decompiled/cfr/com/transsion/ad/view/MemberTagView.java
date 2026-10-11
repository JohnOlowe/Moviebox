/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.view;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.b;
import com.blankj.utilcode.util.a0;
import com.transsion.ad.R$color;
import com.transsion.ad.R$mipmap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class MemberTagView
extends LinearLayout {
    public MemberTagView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public MemberTagView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public MemberTagView(Context object, AttributeSet object2, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        object2 = new TextView((Context)object);
        ((TextView)object2).setText("Go ad-free");
        Object object3 = ((TextView)object2).getTypeface();
        ((TextView)object2).setTypeface((Typeface)object3, 1);
        n8 = R$color.ad_yellow_light_50;
        n8 = b.getColor((Context)object, n8);
        ((TextView)object2).setTextColor(n8);
        ((TextView)object2).setTextSize(12.0f);
        int n9 = -2;
        object3 = new LinearLayout.LayoutParams(n9, n9);
        ((LinearLayout.LayoutParams)object3).gravity = n9 = 16;
        this.addView((View)object2, (ViewGroup.LayoutParams)object3);
        object2 = new ImageView((Context)object);
        int n10 = R$mipmap.ad_member_arrow_right;
        ((ImageView)object2).setImageResource(n10);
        float f9 = 14.0f;
        int n11 = a0.a(f9);
        n8 = a0.a(f9);
        object = new LinearLayout.LayoutParams(n11, n8);
        n8 = a0.a(2.0f);
        ((ViewGroup.MarginLayoutParams)object).setMarginStart(n8);
        ((LinearLayout.LayoutParams)object).gravity = n9;
        this.addView((View)object2, (ViewGroup.LayoutParams)object);
    }

    public /* synthetic */ MemberTagView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }
}

