/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.util.AttributeSet;
import com.noober.background.BackgroundFactory;
import com.transsion.shorttv.R$styleable;
import com.transsion.shorttv_pugc.base.widget.TnTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvGradientTextView
extends TnTextView {
    private int b;
    private int c;
    private int d;

    public ShortTvGradientTextView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public ShortTvGradientTextView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public ShortTvGradientTextView(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        this.b = -65536;
        this.d = -16776961;
        BackgroundFactory.setViewBackground((Context)object, attributeSet, this);
        int[] nArray = R$styleable.ShortTvGradientTextView;
        object = ((Context)object).obtainStyledAttributes(attributeSet, nArray, 0, 0);
        Intrinsics.g(object, "obtainStyledAttributes(...)");
        int n9 = R$styleable.ShortTvGradientTextView_gradientTvStartColor;
        n8 = -1;
        this.b = n9 = ((TypedArray)object).getColor(n9, n8);
        n9 = R$styleable.ShortTvGradientTextView_gradientTvCenterColor;
        this.c = n9 = ((TypedArray)object).getColor(n9, 0);
        n9 = R$styleable.ShortTvGradientTextView_gradientTvEndColor;
        this.d = n9 = ((TypedArray)object).getColor(n9, n8);
        ((TypedArray)object).recycle();
    }

    public /* synthetic */ ShortTvGradientTextView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    private final void c() {
        int[] nArray;
        Object object;
        int n8 = this.c;
        int n9 = 1;
        int n10 = 0;
        int n11 = 2;
        if (n8 == 0) {
            object = new int[n11];
            object[0] = n11 = this.b;
            object[n9] = n10 = this.d;
            nArray = object;
        } else {
            int n12;
            int n13 = 3;
            int[] nArray2 = new int[n13];
            nArray2[0] = n12 = this.b;
            nArray2[n9] = n8;
            nArray2[n11] = n8 = this.d;
            nArray = nArray2;
        }
        object = new LinearGradient;
        float f9 = this.getWidth();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        object(0.0f, 0.0f, f9, 0.0f, nArray, (float[])null, tileMode);
        this.getPaint().setShader((Shader)object);
        this.invalidate();
    }

    protected void onLayout(boolean bl, int n8, int n9, int n10, int n11) {
        super.onLayout(bl, n8, n9, n10, n11);
        if (bl) {
            this.c();
        }
    }

    public final void setGradientColors(int n8, int n9, int n10) {
        this.b = n8;
        this.c = n9;
        this.d = n10;
        this.c();
    }
}

