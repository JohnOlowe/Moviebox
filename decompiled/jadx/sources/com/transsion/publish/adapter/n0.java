package com.transsion.publish.adapter;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.publish.R$id;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class n0 extends RecyclerView.b0 {

    /* renamed from: a  reason: collision with root package name */
    private ShapeableImageView f59302a;

    /* renamed from: b  reason: collision with root package name */
    private AppCompatTextView f59303b;

    /* renamed from: c  reason: collision with root package name */
    private AppCompatTextView f59304c;

    /* renamed from: d  reason: collision with root package name */
    private AppCompatImageView f59305d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public n0(View view) {
        super(view);
        Intrinsics.h(view, "itemView");
        View findViewById = view.findViewById(R$id.ivCover);
        Intrinsics.g(findViewById, "findViewById(...)");
        this.f59302a = (ShapeableImageView) findViewById;
        View findViewById2 = view.findViewById(R$id.tvSubjectTitle);
        Intrinsics.g(findViewById2, "findViewById(...)");
        this.f59303b = (AppCompatTextView) findViewById2;
        View findViewById3 = view.findViewById(R$id.tvSubjectYear);
        Intrinsics.g(findViewById3, "findViewById(...)");
        this.f59304c = (AppCompatTextView) findViewById3;
        View findViewById4 = view.findViewById(R$id.iv_publish_subject_delete);
        Intrinsics.g(findViewById4, "findViewById(...)");
        this.f59305d = (AppCompatImageView) findViewById4;
    }

    public final ShapeableImageView f() {
        return this.f59302a;
    }

    public final AppCompatImageView g() {
        return this.f59305d;
    }

    public final AppCompatTextView h() {
        return this.f59304c;
    }

    public final AppCompatTextView i() {
        return this.f59303b;
    }
}
