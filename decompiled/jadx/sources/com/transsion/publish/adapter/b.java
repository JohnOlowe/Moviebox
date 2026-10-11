package com.transsion.publish.adapter;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.transsion.publish.R$id;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class b extends RecyclerView.b0 {

    /* renamed from: a  reason: collision with root package name */
    private TextView f59205a;

    /* renamed from: b  reason: collision with root package name */
    private TextView f59206b;

    /* renamed from: c  reason: collision with root package name */
    private FrameLayout f59207c;

    /* renamed from: d  reason: collision with root package name */
    private ImageView f59208d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(View view) {
        super(view);
        Intrinsics.h(view, "itemView");
        View findViewById = view.findViewById(R$id.tv_title);
        Intrinsics.g(findViewById, "findViewById(...)");
        this.f59205a = (TextView) findViewById;
        View findViewById2 = view.findViewById(R$id.tv_desc);
        Intrinsics.g(findViewById2, "findViewById(...)");
        this.f59206b = (TextView) findViewById2;
        View findViewById3 = view.findViewById(R$id.rl_close);
        Intrinsics.g(findViewById3, "findViewById(...)");
        this.f59207c = (FrameLayout) findViewById3;
        View findViewById4 = view.findViewById(R$id.iv_play);
        Intrinsics.g(findViewById4, "findViewById(...)");
        this.f59208d = (ImageView) findViewById4;
    }

    public final ImageView f() {
        return this.f59208d;
    }

    public final FrameLayout g() {
        return this.f59207c;
    }

    public final TextView h() {
        return this.f59206b;
    }

    public final TextView i() {
        return this.f59205a;
    }
}
