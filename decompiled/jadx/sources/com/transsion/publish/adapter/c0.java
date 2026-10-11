package com.transsion.publish.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.transsion.publish.R$id;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class c0 extends RecyclerView.b0 {

    /* renamed from: a  reason: collision with root package name */
    private ImageView f59218a;

    /* renamed from: b  reason: collision with root package name */
    private TextView f59219b;

    /* renamed from: c  reason: collision with root package name */
    private TextView f59220c;

    /* renamed from: d  reason: collision with root package name */
    private TextView f59221d;

    /* renamed from: e  reason: collision with root package name */
    private ImageView f59222e;

    /* renamed from: f  reason: collision with root package name */
    private View f59223f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c0(View view) {
        super(view);
        Intrinsics.h(view, "itemView");
        View findViewById = view.findViewById(R$id.sv_item_cover);
        Intrinsics.g(findViewById, "findViewById(...)");
        this.f59218a = (ImageView) findViewById;
        View findViewById2 = view.findViewById(R$id.tv_title);
        Intrinsics.g(findViewById2, "findViewById(...)");
        this.f59219b = (TextView) findViewById2;
        View findViewById3 = view.findViewById(R$id.tv_desc);
        Intrinsics.g(findViewById3, "findViewById(...)");
        this.f59220c = (TextView) findViewById3;
        View findViewById4 = view.findViewById(R$id.tv_select);
        Intrinsics.g(findViewById4, "findViewById(...)");
        this.f59221d = (TextView) findViewById4;
        View findViewById5 = view.findViewById(R$id.iv_play);
        Intrinsics.g(findViewById5, "findViewById(...)");
        this.f59222e = (ImageView) findViewById5;
        View findViewById6 = view.findViewById(R$id.view_masking);
        Intrinsics.g(findViewById6, "findViewById(...)");
        this.f59223f = findViewById6;
    }

    public final ImageView f() {
        return this.f59222e;
    }

    public final TextView g() {
        return this.f59220c;
    }

    public final TextView h() {
        return this.f59221d;
    }

    public final TextView i() {
        return this.f59219b;
    }

    public final View j() {
        return this.f59223f;
    }
}
