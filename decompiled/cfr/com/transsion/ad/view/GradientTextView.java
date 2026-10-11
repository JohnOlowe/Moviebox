/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.b;
import com.transsion.ad.R$color;
import com.transsion.ad.R$styleable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public class GradientTextView
extends AppCompatTextView {
    private int a;
    private int b;

    public GradientTextView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public GradientTextView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public GradientTextView(Context object, AttributeSet object2, int n8) {
        String string2 = "context";
        Intrinsics.h(object, string2);
        super((Context)object, (AttributeSet)object2, n8);
        n8 = R$color.ad_white_6;
        this.a = n8 = androidx.core.content.b.getColor((Context)object, n8);
        n8 = R$color.ad_bg_01;
        this.b = n8 = androidx.core.content.b.getColor((Context)object, n8);
        if (object2 != null) {
            int[] nArray = R$styleable.GradientTextView;
            object = ((Context)object).obtainStyledAttributes((AttributeSet)object2, nArray);
            object2 = "obtainStyledAttributes(...)";
            Intrinsics.g(object, (String)object2);
            int n9 = R$styleable.GradientTextView_startColor;
            n8 = this.a;
            this.a = n9 = ((TypedArray)object).getColor(n9, n8);
            n9 = R$styleable.GradientTextView_endColor;
            n8 = this.b;
            this.b = n9 = ((TypedArray)object).getColor(n9, n8);
            ((TypedArray)object).recycle();
        }
        this.b();
    }

    public /* synthetic */ GradientTextView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    private final void b() {
        float f9 = this.getWidth();
        int n8 = this.a;
        int n9 = this.b;
        int[] nArray = new int[]{n8, n9, n9};
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, f9, 0.0f, nArray, null, tileMode);
        this.getPaint().setShader(linearGradient);
        this.invalidate();
    }

    protected void onLayout(boolean bl, int n8, int n9, int n10, int n11) {
        super.onLayout(bl, n8, n9, n10, n11);
        if (bl) {
            this.b();
        }
    }

    public final void setGradientColors(int n8, int n9) {
        this.a = n8;
        this.b = n9;
        this.b();
    }
}

