/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.transsion.member.R$layout;
import com.transsion.member.R$string;
import kotlin.jvm.internal.Intrinsics;
import wm.q;

public final class PointView
extends ConstraintLayout {
    public static final int $stable = 8;
    private final q a;

    public PointView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public PointView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public PointView(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        int n9 = R$layout.point_layout;
        View.inflate((Context)object, n9, this);
        object = q.a(this);
        Intrinsics.g(object, "bind(...)");
        this.a = object;
    }

    public final void setPoints(int n8) {
        int n9 = 10000;
        if (n8 < n9) {
            AppCompatTextView appCompatTextView = this.a.c;
            String string2 = String.valueOf(n8);
            appCompatTextView.setText(string2);
        } else {
            AppCompatTextView appCompatTextView = this.a.c;
            Object object = this.getContext();
            int n10 = R$string.member_points_max;
            object = ((Context)object).getString(n10);
            appCompatTextView.setText((CharSequence)object);
        }
    }
}

