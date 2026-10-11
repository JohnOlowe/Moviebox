/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.view;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import kotlin.jvm.internal.Intrinsics;

final class RoundedCornerLayout$a
extends ViewOutlineProvider {
    private final float a;

    public RoundedCornerLayout$a(float f9) {
        this.a = f9;
    }

    public void getOutline(View view, Outline outline) {
        Intrinsics.h(view, "view");
        Intrinsics.h(outline, "outline");
        int n8 = view.getWidth();
        int n9 = view.getHeight();
        float f9 = this.a;
        outline.setRoundRect(0, 0, n8, n9, f9);
    }
}

