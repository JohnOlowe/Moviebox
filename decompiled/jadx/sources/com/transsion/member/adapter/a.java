package com.transsion.member.adapter;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class a extends RecyclerView.l {

    /* renamed from: a  reason: collision with root package name */
    private final int f55328a;

    /* renamed from: b  reason: collision with root package name */
    private final int f55329b;

    public a(int i11, int i12) {
        this.f55328a = i11;
        this.f55329b = i12;
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.y yVar) {
        Intrinsics.h(rect, "outRect");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Intrinsics.h(recyclerView, "parent");
        Intrinsics.h(yVar, "state");
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        int i11 = this.f55328a;
        int i12 = childAdapterPosition % i11;
        int i13 = this.f55329b;
        rect.left = ((i11 - i12) * i13) / i11;
        rect.right = (i13 * (i12 + 1)) / i11;
    }
}
