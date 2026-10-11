/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.ui.widget;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.google.android.flexbox.FlexboxLayout;
import kotlin.jvm.internal.Intrinsics;

public final class a$a
extends RecyclerView$b0 {
    private final TextView a;
    private final FlexboxLayout b;

    public a$a(View view, TextView textView, FlexboxLayout flexboxLayout) {
        Intrinsics.h(view, "itemView");
        Intrinsics.h(textView, "title");
        Intrinsics.h(flexboxLayout, "flexbox");
        super(view);
        this.a = textView;
        this.b = flexboxLayout;
    }

    public final FlexboxLayout f() {
        return this.b;
    }

    public final TextView g() {
        return this.a;
    }
}

