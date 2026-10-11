/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.adapter;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.transsion.publish.R$id;
import kotlin.jvm.internal.Intrinsics;

public final class w
extends RecyclerView$b0 {
    private TextView a;
    private View b;

    public w(View view) {
        Intrinsics.h(view, "itemView");
        super(view);
        int n8 = R$id.tvGroup;
        Object object = view.findViewById(n8);
        String string2 = "findViewById(...)";
        Intrinsics.g(object, string2);
        object = (TextView)object;
        this.a = object;
        n8 = R$id.iv_publish_group_delete;
        view = view.findViewById(n8);
        Intrinsics.g(view, string2);
        this.b = view;
    }

    public final View f() {
        return this.b;
    }

    public final TextView g() {
        return this.a;
    }
}

