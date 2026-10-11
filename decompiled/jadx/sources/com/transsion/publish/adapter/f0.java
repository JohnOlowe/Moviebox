package com.transsion.publish.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.transsion.publish.R$id;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class f0 extends RecyclerView.b0 {

    /* renamed from: a  reason: collision with root package name */
    private ImageView f59247a;

    /* renamed from: b  reason: collision with root package name */
    private TextView f59248b;

    /* renamed from: c  reason: collision with root package name */
    private View f59249c;

    /* renamed from: d  reason: collision with root package name */
    private View f59250d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f0(View view) {
        super(view);
        Intrinsics.h(view, "itemView");
        View findViewById = view.findViewById(R$id.sv_item_cover);
        Intrinsics.g(findViewById, "findViewById(...)");
        this.f59247a = (ImageView) findViewById;
        View findViewById2 = view.findViewById(R$id.tv_select);
        Intrinsics.g(findViewById2, "findViewById(...)");
        this.f59248b = (TextView) findViewById2;
        View findViewById3 = view.findViewById(R$id.view_masking);
        Intrinsics.g(findViewById3, "findViewById(...)");
        this.f59249c = findViewById3;
        View findViewById4 = view.findViewById(R$id.rl_select);
        Intrinsics.g(findViewById4, "findViewById(...)");
        this.f59250d = findViewById4;
    }

    public final ImageView f() {
        return this.f59247a;
    }

    public final View g() {
        return this.f59250d;
    }

    public final TextView h() {
        return this.f59248b;
    }

    public final View i() {
        return this.f59249c;
    }
}
