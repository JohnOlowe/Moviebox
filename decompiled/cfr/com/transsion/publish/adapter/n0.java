/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.adapter;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.publish.R$id;
import kotlin.jvm.internal.Intrinsics;

public final class n0
extends RecyclerView$b0 {
    private ShapeableImageView a;
    private AppCompatTextView b;
    private AppCompatTextView c;
    private AppCompatImageView d;

    public n0(View view) {
        Intrinsics.h(view, "itemView");
        super(view);
        int n8 = R$id.ivCover;
        Object object = view.findViewById(n8);
        String string2 = "findViewById(...)";
        Intrinsics.g(object, string2);
        object = (ShapeableImageView)object;
        this.a = object;
        n8 = R$id.tvSubjectTitle;
        object = view.findViewById(n8);
        Intrinsics.g(object, string2);
        object = (AppCompatTextView)object;
        this.b = object;
        n8 = R$id.tvSubjectYear;
        object = view.findViewById(n8);
        Intrinsics.g(object, string2);
        object = (AppCompatTextView)object;
        this.c = object;
        n8 = R$id.iv_publish_subject_delete;
        view = view.findViewById(n8);
        Intrinsics.g(view, string2);
        view = (AppCompatImageView)view;
        this.d = view;
    }

    public final ShapeableImageView f() {
        return this.a;
    }

    public final AppCompatImageView g() {
        return this.d;
    }

    public final AppCompatTextView h() {
        return this.c;
    }

    public final AppCompatTextView i() {
        return this.b;
    }
}

