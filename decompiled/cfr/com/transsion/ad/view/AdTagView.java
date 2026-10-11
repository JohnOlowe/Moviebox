/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.transsion.ad.R$layout;
import com.transsion.ad.scene.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class AdTagView
extends FrameLayout {
    public AdTagView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public AdTagView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public AdTagView(Context object, AttributeSet attributeSet, int n8) {
        String string2 = "context";
        Intrinsics.h(object, string2);
        super((Context)object, attributeSet, n8);
        int n9 = R$layout.tag_ad_layout;
        View.inflate((Context)object, n9, this);
        object = b.a;
        boolean n10 = ((b)object).m();
        if (n10) {
            int n11 = 4;
            this.setVisibility(n11);
        }
    }

    public /* synthetic */ AdTagView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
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

