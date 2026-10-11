package com.transsion.shorttv.base.widget;

import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class f extends RecyclerView.l {

    /* renamed from: a  reason: collision with root package name */
    private final int f65120a;

    public f(int i11) {
        this.f65120a = i11;
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.y yVar) {
        int i11;
        Intrinsics.h(rect, "outRect");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Intrinsics.h(recyclerView, "parent");
        Intrinsics.h(yVar, "state");
        super.getItemOffsets(rect, view, recyclerView, yVar);
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter != null) {
                i11 = adapter.getItemCount();
            } else {
                i11 = 0;
            }
            if (childAdapterPosition == i11 - 1) {
                rect.left = 0;
            } else {
                rect.left = this.f65120a;
            }
        } else if (childAdapterPosition == 0) {
            rect.left = 0;
        } else {
            rect.left = this.f65120a;
        }
    }
}
