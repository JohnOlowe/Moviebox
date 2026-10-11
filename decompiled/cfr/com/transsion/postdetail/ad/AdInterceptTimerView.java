/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ad;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.transsion.postdetail.R$layout;
import kotlin.jvm.internal.Intrinsics;
import so.f;

public final class AdInterceptTimerView
extends LinearLayout {
    private f a;

    public AdInterceptTimerView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public AdInterceptTimerView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public AdInterceptTimerView(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        object = LayoutInflater.from(this.getContext());
        int n9 = R$layout.ad_intercept_timer;
        this.a = object = f.a(((LayoutInflater)object).inflate(n9, (ViewGroup)this));
    }

    public final f getBind() {
        return this.a;
    }

    public final void setBind(f f9) {
        this.a = f9;
    }
}

