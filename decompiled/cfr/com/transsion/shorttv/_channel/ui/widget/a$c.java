/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.ui.widget;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.google.android.material.slider.RangeSlider;
import kotlin.jvm.internal.Intrinsics;

public final class a$c
extends RecyclerView$b0 {
    private final TextView a;
    private final RangeSlider b;
    private final TextView c;
    private final TextView d;

    public a$c(View view, TextView textView, RangeSlider rangeSlider, TextView textView2, TextView textView3) {
        Intrinsics.h(view, "itemView");
        Intrinsics.h(textView, "title");
        Intrinsics.h(rangeSlider, "slider");
        Intrinsics.h(textView2, "startLabel");
        Intrinsics.h(textView3, "endLabel");
        super(view);
        this.a = textView;
        this.b = rangeSlider;
        this.c = textView2;
        this.d = textView3;
    }

    public final TextView f() {
        return this.d;
    }

    public final RangeSlider g() {
        return this.b;
    }

    public final TextView h() {
        return this.c;
    }

    public final TextView i() {
        return this.a;
    }
}

