/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.adapter;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.transsion.publish.R$id;
import kotlin.jvm.internal.Intrinsics;

public final class b
extends RecyclerView$b0 {
    private TextView a;
    private TextView b;
    private FrameLayout c;
    private ImageView d;

    public b(View view) {
        Intrinsics.h(view, "itemView");
        super(view);
        int n8 = R$id.tv_title;
        Object object = view.findViewById(n8);
        String string2 = "findViewById(...)";
        Intrinsics.g(object, string2);
        object = (TextView)object;
        this.a = object;
        n8 = R$id.tv_desc;
        object = view.findViewById(n8);
        Intrinsics.g(object, string2);
        object = (TextView)object;
        this.b = object;
        n8 = R$id.rl_close;
        object = view.findViewById(n8);
        Intrinsics.g(object, string2);
        object = (FrameLayout)object;
        this.c = object;
        n8 = R$id.iv_play;
        view = view.findViewById(n8);
        Intrinsics.g(view, string2);
        view = (ImageView)view;
        this.d = view;
    }

    public final ImageView f() {
        return this.d;
    }

    public final FrameLayout g() {
        return this.c;
    }

    public final TextView h() {
        return this.b;
    }

    public final TextView i() {
        return this.a;
    }
}

