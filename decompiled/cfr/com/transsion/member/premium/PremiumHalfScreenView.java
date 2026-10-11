/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.premium;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import wm.w;

public final class PremiumHalfScreenView
extends FrameLayout {
    public static final int $stable = 8;
    private final w a;

    public PremiumHalfScreenView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public PremiumHalfScreenView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public PremiumHalfScreenView(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        object = w.c(LayoutInflater.from((Context)object), this, true);
        Intrinsics.g(object, "inflate(...)");
        this.a = object;
    }

    public /* synthetic */ PremiumHalfScreenView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    public final w getBinding() {
        return this.a;
    }
}

