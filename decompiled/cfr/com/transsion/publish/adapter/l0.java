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

public final class l0
extends RecyclerView$b0 {
    private ImageView a;
    private View b;
    private View c;
    private TextView d;

    public l0(View view) {
        ImageView imageView;
        Intrinsics.e(view);
        super(view);
        int n8 = R$id.iv_photo;
        this.a = imageView = (ImageView)view.findViewById(n8);
        n8 = R$id.iv_clear;
        imageView = view.findViewById(n8);
        this.b = imageView;
        n8 = R$id.rl_add;
        imageView = view.findViewById(n8);
        this.c = imageView;
        n8 = R$id.tv_number;
        view = (TextView)view.findViewById(n8);
        this.d = view;
    }

    public final View f() {
        return this.c;
    }

    public final View g() {
        return this.b;
    }

    public final ImageView h() {
        return this.a;
    }

    public final TextView i() {
        return this.d;
    }
}

