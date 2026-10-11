package com.transsion.publish.adapter;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.transsion.publish.R$id;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class z extends RecyclerView.b0 {

    /* renamed from: a  reason: collision with root package name */
    private TextView f59330a;

    /* renamed from: b  reason: collision with root package name */
    private View f59331b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public z(View view) {
        super(view);
        Intrinsics.h(view, "itemView");
        View findViewById = view.findViewById(R$id.tvLocation);
        Intrinsics.g(findViewById, "findViewById(...)");
        this.f59330a = (TextView) findViewById;
        View findViewById2 = view.findViewById(R$id.iv_publish_location_delete);
        Intrinsics.g(findViewById2, "findViewById(...)");
        this.f59331b = findViewById2;
    }

    public final View f() {
        return this.f59331b;
    }

    public final TextView g() {
        return this.f59330a;
    }
}
