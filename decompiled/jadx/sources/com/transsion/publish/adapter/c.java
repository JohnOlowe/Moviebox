package com.transsion.publish.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.transsion.publish.R$id;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class c extends RecyclerView.b0 {

    /* renamed from: a  reason: collision with root package name */
    private ImageView f59214a;

    /* renamed from: b  reason: collision with root package name */
    private View f59215b;

    /* renamed from: c  reason: collision with root package name */
    private View f59216c;

    /* renamed from: d  reason: collision with root package name */
    private TextView f59217d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(View view) {
        super(view);
        Intrinsics.e(view);
        this.f59214a = (ImageView) view.findViewById(R$id.iv_photo);
        this.f59215b = view.findViewById(R$id.iv_clear);
        this.f59216c = view.findViewById(R$id.rl_add);
        this.f59217d = (TextView) view.findViewById(R$id.tv_number);
    }

    public final View f() {
        return this.f59216c;
    }

    public final View g() {
        return this.f59215b;
    }

    public final ImageView h() {
        return this.f59214a;
    }

    public final TextView i() {
        return this.f59217d;
    }
}
