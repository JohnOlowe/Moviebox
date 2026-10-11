package com.transsion.publish.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.transsion.publish.R$id;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class m0 extends RecyclerView.b0 {

    /* renamed from: a  reason: collision with root package name */
    private ImageView f59295a;

    /* renamed from: b  reason: collision with root package name */
    private View f59296b;

    /* renamed from: c  reason: collision with root package name */
    private TextView f59297c;

    /* renamed from: d  reason: collision with root package name */
    private TextView f59298d;

    /* renamed from: e  reason: collision with root package name */
    private View f59299e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public m0(View view) {
        super(view);
        Intrinsics.h(view, "itemView");
        View findViewById = view.findViewById(R$id.sv_item_cover);
        Intrinsics.g(findViewById, "findViewById(...)");
        this.f59295a = (ImageView) findViewById;
        View findViewById2 = view.findViewById(R$id.sv_item_layer);
        Intrinsics.g(findViewById2, "findViewById(...)");
        this.f59296b = findViewById2;
        View findViewById3 = view.findViewById(R$id.sv_item_duration);
        Intrinsics.g(findViewById3, "findViewById(...)");
        this.f59297c = (TextView) findViewById3;
        View findViewById4 = view.findViewById(R$id.tv_select);
        Intrinsics.g(findViewById4, "findViewById(...)");
        this.f59298d = (TextView) findViewById4;
        View findViewById5 = view.findViewById(R$id.rl_select);
        Intrinsics.g(findViewById5, "findViewById(...)");
        this.f59299e = findViewById5;
    }

    public final ImageView f() {
        return this.f59295a;
    }

    public final View g() {
        return this.f59296b;
    }

    public final View h() {
        return this.f59299e;
    }

    public final TextView i() {
        return this.f59297c;
    }

    public final TextView j() {
        return this.f59298d;
    }
}
