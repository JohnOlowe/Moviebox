/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.interest;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.transsnet.login.R$id;
import kotlin.jvm.internal.Intrinsics;

public final class f$a
extends RecyclerView$b0 {
    private final AppCompatTextView a;
    private final AppCompatImageView b;

    public f$a(View view) {
        Intrinsics.h(view, "view");
        super(view);
        int n8 = R$id.tv_interest;
        Object object = view.findViewById(n8);
        String string2 = "findViewById(...)";
        Intrinsics.g(object, string2);
        object = (AppCompatTextView)object;
        this.a = object;
        n8 = R$id.iv_interest;
        view = view.findViewById(n8);
        Intrinsics.g(view, string2);
        view = (AppCompatImageView)view;
        this.b = view;
    }

    public final AppCompatImageView f() {
        return this.b;
    }

    public final AppCompatTextView g() {
        return this.a;
    }
}

