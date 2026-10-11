package com.transsion.publish.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.transsion.publish.R$id;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class l0 extends RecyclerView.b0 {

    /* renamed from: a  reason: collision with root package name */
    private ImageView f59290a;

    /* renamed from: b  reason: collision with root package name */
    private View f59291b;

    /* renamed from: c  reason: collision with root package name */
    private View f59292c;

    /* renamed from: d  reason: collision with root package name */
    private TextView f59293d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public l0(View view) {
        super(view);
        Intrinsics.e(view);
        this.f59290a = (ImageView) view.findViewById(R$id.iv_photo);
        this.f59291b = view.findViewById(R$id.iv_clear);
        this.f59292c = view.findViewById(R$id.rl_add);
        this.f59293d = (TextView) view.findViewById(R$id.tv_number);
    }

    public final View f() {
        return this.f59292c;
    }

    public final View g() {
        return this.f59291b;
    }

    public final ImageView h() {
        return this.f59290a;
    }

    public final TextView i() {
        return this.f59293d;
    }
}
