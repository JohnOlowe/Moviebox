/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.transsion.publish.R$id;
import kotlin.jvm.internal.Intrinsics;

public final class y
extends RecyclerView$b0 {
    private ImageView a;
    private TextView b;
    private View c;
    private View d;
    private View e;

    public y(View view) {
        Intrinsics.h(view, "itemView");
        super(view);
        int n8 = R$id.iv_cover;
        Object object = view.findViewById(n8);
        String string2 = "findViewById(...)";
        Intrinsics.g(object, string2);
        object = (ImageView)object;
        this.a = object;
        n8 = R$id.tv_title;
        object = view.findViewById(n8);
        Intrinsics.g(object, string2);
        object = (TextView)object;
        this.b = object;
        n8 = R$id.tv_desc;
        object = view.findViewById(n8);
        Intrinsics.g(object, string2);
        this.c = object;
        n8 = R$id.rl_close;
        object = view.findViewById(n8);
        Intrinsics.g(object, string2);
        this.d = object;
        n8 = R$id.layout;
        view = view.findViewById(n8);
        Intrinsics.g(view, string2);
        this.e = view;
    }

    public final View f() {
        return this.d;
    }

    public final TextView g() {
        return this.b;
    }
}

