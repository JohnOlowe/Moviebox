/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.transsion.member.R$layout;
import kotlin.jvm.internal.Intrinsics;
import wm.r;

public final class PremiumInfoView
extends ConstraintLayout {
    public static final int $stable = 8;
    private final r a;

    public PremiumInfoView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public PremiumInfoView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public PremiumInfoView(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        int n9 = R$layout.premium_info_layout;
        View.inflate((Context)object, n9, this);
        object = r.a(this);
        Intrinsics.g(object, "bind(...)");
        this.a = object;
    }
}

