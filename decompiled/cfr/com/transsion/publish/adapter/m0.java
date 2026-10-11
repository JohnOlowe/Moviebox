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

public final class m0
extends RecyclerView$b0 {
    private ImageView a;
    private View b;
    private TextView c;
    private TextView d;
    private View e;

    public m0(View view) {
        Intrinsics.h(view, "itemView");
        super(view);
        int n8 = R$id.sv_item_cover;
        Object object = view.findViewById(n8);
        String string2 = "findViewById(...)";
        Intrinsics.g(object, string2);
        object = (ImageView)object;
        this.a = object;
        n8 = R$id.sv_item_layer;
        object = view.findViewById(n8);
        Intrinsics.g(object, string2);
        this.b = object;
        n8 = R$id.sv_item_duration;
        object = view.findViewById(n8);
        Intrinsics.g(object, string2);
        object = (TextView)object;
        this.c = object;
        n8 = R$id.tv_select;
        object = view.findViewById(n8);
        Intrinsics.g(object, string2);
        object = (TextView)object;
        this.d = object;
        n8 = R$id.rl_select;
        view = view.findViewById(n8);
        Intrinsics.g(view, string2);
        this.e = view;
    }

    public final ImageView f() {
        return this.a;
    }

    public final View g() {
        return this.b;
    }

    public final View h() {
        return this.e;
    }

    public final TextView i() {
        return this.c;
    }

    public final TextView j() {
        return this.d;
    }
}

