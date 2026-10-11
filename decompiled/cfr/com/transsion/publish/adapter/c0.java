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

public final class c0
extends RecyclerView$b0 {
    private ImageView a;
    private TextView b;
    private TextView c;
    private TextView d;
    private ImageView e;
    private View f;

    public c0(View view) {
        Intrinsics.h(view, "itemView");
        super(view);
        int n8 = R$id.sv_item_cover;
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
        object = (TextView)object;
        this.c = object;
        n8 = R$id.tv_select;
        object = view.findViewById(n8);
        Intrinsics.g(object, string2);
        object = (TextView)object;
        this.d = object;
        n8 = R$id.iv_play;
        object = view.findViewById(n8);
        Intrinsics.g(object, string2);
        object = (ImageView)object;
        this.e = object;
        n8 = R$id.view_masking;
        view = view.findViewById(n8);
        Intrinsics.g(view, string2);
        this.f = view;
    }

    public final ImageView f() {
        return this.e;
    }

    public final TextView g() {
        return this.c;
    }

    public final TextView h() {
        return this.d;
    }

    public final TextView i() {
        return this.b;
    }

    public final View j() {
        return this.f;
    }
}

