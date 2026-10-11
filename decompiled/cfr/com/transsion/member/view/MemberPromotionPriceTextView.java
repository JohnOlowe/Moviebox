/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.text.TextPaint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class MemberPromotionPriceTextView
extends AppCompatTextView {
    public static final int $stable = 8;

    public MemberPromotionPriceTextView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 2, null);
    }

    public MemberPromotionPriceTextView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        super(context, attributeSet);
    }

    public /* synthetic */ MemberPromotionPriceTextView(Context context, AttributeSet attributeSet, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    protected void onSizeChanged(int n8, int n9, int n10, int n11) {
        LinearGradient linearGradient;
        super.onSizeChanged(n8, n9, n10, n11);
        TextPaint textPaint = this.getPaint();
        if (n8 > 0) {
            float f9 = n8;
            n8 = -99025;
            n11 = -308163;
            int[] nArray = new int[]{n8, n11};
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            linearGradient = new LinearGradient(0.0f, 0.0f, f9, 0.0f, nArray, null, tileMode);
        } else {
            n10 = 0;
            linearGradient = null;
        }
        textPaint.setShader(linearGradient);
    }
}

