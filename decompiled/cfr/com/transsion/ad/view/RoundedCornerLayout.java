/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import com.transsion.ad.R$styleable;
import com.transsion.ad.view.RoundedCornerLayout$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class RoundedCornerLayout
extends FrameLayout {
    private float a;

    public RoundedCornerLayout(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public RoundedCornerLayout(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public RoundedCornerLayout(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        int[] nArray = R$styleable.RoundedCornerLayout;
        Intrinsics.g(nArray, "RoundedCornerLayout");
        boolean bl = false;
        object = ((Context)object).obtainStyledAttributes(attributeSet, nArray, 0, 0);
        int n9 = R$styleable.RoundedCornerLayout_cornerRadius;
        n8 = 0;
        nArray = null;
        float f9 = ((TypedArray)object).getDimension(n9, 0.0f);
        this.setCornerRadius(f9);
        ((TypedArray)object).recycle();
        f9 = this.a;
        object = new RoundedCornerLayout$a(f9);
        this.setOutlineProvider((ViewOutlineProvider)object);
        float f10 = this.a;
        float f11 = f10 - 0.0f;
        float f12 = f11 == 0.0f ? 0 : (f11 > 0.0f ? 1 : -1);
        if (f12 > 0) {
            bl = true;
        }
        this.setClipToOutline(bl);
    }

    public /* synthetic */ RoundedCornerLayout(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    public final float getCornerRadius() {
        return this.a;
    }

    public final void setCornerRadius(float f9) {
        this.a = f9;
        RoundedCornerLayout$a roundedCornerLayout$a = new RoundedCornerLayout$a(f9);
        this.setOutlineProvider(roundedCornerLayout$a);
        roundedCornerLayout$a = null;
        float f10 = f9 - 0.0f;
        float f11 = f10 == 0.0f ? 0 : (f10 > 0.0f ? 1 : -1);
        if (f11 > 0) {
            f11 = 1.0f;
            f9 = Float.MIN_VALUE;
        } else {
            f11 = 0.0f;
            f9 = 0.0f;
        }
        this.setClipToOutline((boolean)f11);
    }
}

