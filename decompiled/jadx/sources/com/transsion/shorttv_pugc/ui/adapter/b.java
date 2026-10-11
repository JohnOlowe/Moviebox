package com.transsion.shorttv_pugc.ui.adapter;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.jvm.internal.Intrinsics;
import ms.e0;

/* compiled from: source */
public final class b extends RecyclerView.b0 {

    /* renamed from: a  reason: collision with root package name */
    private final e0 f66222a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(View view) {
        super(view);
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        e0 a11 = e0.a(view);
        Intrinsics.g(a11, "bind(...)");
        this.f66222a = a11;
    }

    public final e0 f() {
        return this.f66222a;
    }
}
