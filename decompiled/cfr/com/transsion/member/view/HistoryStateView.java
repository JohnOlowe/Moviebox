/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.blankj.utilcode.util.a0;
import com.tn.lib.view.StateView;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$mipmap;
import com.transsion.baseui.R$drawable;
import kotlin.jvm.internal.Intrinsics;
import th.b;

public final class HistoryStateView
extends StateView {
    public static final int $stable = 8;

    public HistoryStateView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public HistoryStateView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public HistoryStateView(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        super(context, attributeSet, n8);
    }

    protected void b(Context object, AttributeSet object2) {
        Object object3 = "context";
        Intrinsics.h(object, (String)object3);
        super.b((Context)object, (AttributeSet)object2);
        object = this.getMViewBinding();
        if (object != null) {
            object2 = ((b)object).f;
            int n8 = R$drawable.bg_radius_8_color_white_10p;
            ((View)object2).setBackgroundResource(n8);
            object2 = ((b)object).f;
            object3 = this.getResources();
            int n9 = R$color.common_white;
            n8 = ((Resources)object3).getColor(n9);
            ((TextView)object2).setTextColor(n8);
            object2 = ((b)object).f.getLayoutParams();
            ((ViewGroup.LayoutParams)object2).width = -2;
            float f9 = 40.0f;
            ((ViewGroup.LayoutParams)object2).height = n8 = a0.a(f9);
            ((b)object).f.setLayoutParams((ViewGroup.LayoutParams)object2);
            float f10 = 20.0f;
            int n10 = a0.a(f10);
            object3 = ((b)object).f;
            Typeface typeface = Typeface.defaultFromStyle(1);
            ((TextView)object3).setTypeface(typeface);
            object3 = ((b)object).f;
            n9 = 0;
            typeface = null;
            ((TextView)object3).setPadding(n10, 0, n10, 0);
            object = ((b)object).e;
            object2 = this.getResources();
            n8 = R$color.gray_dark_40;
            n10 = ((Resources)object2).getColor(n8);
            ((TextView)object).setTextColor(n10);
        }
    }

    protected int getNoContentResId() {
        return R$mipmap.ic_no_content_dark;
    }

    protected void setNoContentResId(int n8) {
        super.setNoContentResId(n8);
    }
}

