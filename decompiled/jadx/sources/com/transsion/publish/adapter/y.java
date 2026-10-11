package com.transsion.publish.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.transsion.publish.R$id;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class y extends RecyclerView.b0 {

    /* renamed from: a  reason: collision with root package name */
    private ImageView f59325a;

    /* renamed from: b  reason: collision with root package name */
    private TextView f59326b;

    /* renamed from: c  reason: collision with root package name */
    private View f59327c;

    /* renamed from: d  reason: collision with root package name */
    private View f59328d;

    /* renamed from: e  reason: collision with root package name */
    private View f59329e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public y(View view) {
        super(view);
        Intrinsics.h(view, "itemView");
        View findViewById = view.findViewById(R$id.iv_cover);
        Intrinsics.g(findViewById, "findViewById(...)");
        this.f59325a = (ImageView) findViewById;
        View findViewById2 = view.findViewById(R$id.tv_title);
        Intrinsics.g(findViewById2, "findViewById(...)");
        this.f59326b = (TextView) findViewById2;
        View findViewById3 = view.findViewById(R$id.tv_desc);
        Intrinsics.g(findViewById3, "findViewById(...)");
        this.f59327c = findViewById3;
        View findViewById4 = view.findViewById(R$id.rl_close);
        Intrinsics.g(findViewById4, "findViewById(...)");
        this.f59328d = findViewById4;
        View findViewById5 = view.findViewById(R$id.layout);
        Intrinsics.g(findViewById5, "findViewById(...)");
        this.f59329e = findViewById5;
    }

    public final View f() {
        return this.f59328d;
    }

    public final TextView g() {
        return this.f59326b;
    }
}
