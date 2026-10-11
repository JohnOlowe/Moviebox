package com.transsion.moviedetail.staff;

import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class u extends RecyclerView.l {

    /* renamed from: a  reason: collision with root package name */
    private int f56238a;

    /* renamed from: b  reason: collision with root package name */
    private int f56239b;

    /* renamed from: c  reason: collision with root package name */
    private int f56240c;

    /* renamed from: d  reason: collision with root package name */
    private int f56241d;

    /* renamed from: e  reason: collision with root package name */
    private final int f56242e;

    public u(int i11, int i12, int i13, int i14, int i15) {
        this.f56238a = i11;
        this.f56239b = i12;
        this.f56240c = i13;
        this.f56241d = i14;
        this.f56242e = i15;
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.y yVar) {
        boolean z10;
        Intrinsics.h(rect, "outRect");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Intrinsics.h(recyclerView, "parent");
        Intrinsics.h(yVar, "state");
        super.getItemOffsets(rect, view, recyclerView, yVar);
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        RecyclerView.m layoutManager = recyclerView.getLayoutManager();
        if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (layoutManager instanceof GridLayoutManager) {
            int i11 = this.f56242e;
            if (i11 <= 0) {
                i11 = 1;
            }
            int i12 = childAdapterPosition % i11;
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            Intrinsics.f(adapter, "null cannot be cast to non-null type com.transsion.moviedetail.staff.MovieStaffAdapter");
            int itemViewType = ((s) adapter).getItemViewType(childAdapterPosition);
            if (itemViewType != 1) {
                if (itemViewType != 2) {
                    rect.left = 0;
                    rect.right = 0;
                } else {
                    int i13 = this.f56238a;
                    rect.left = i13;
                    rect.right = i13;
                }
            } else if (z10) {
                if (i12 == 0) {
                    rect.right = this.f56238a;
                    rect.left = this.f56239b;
                } else if (i12 == this.f56242e - 1) {
                    rect.right = this.f56239b;
                    rect.left = this.f56238a;
                } else {
                    int i14 = this.f56239b;
                    rect.left = i14;
                    rect.right = i14;
                }
            } else if (i12 == 0) {
                rect.left = this.f56238a;
                rect.right = this.f56239b;
            } else if (i12 == this.f56242e - 1) {
                rect.left = this.f56239b;
                rect.right = this.f56238a;
            } else {
                int i15 = this.f56239b;
                rect.left = i15;
                rect.right = i15;
            }
            rect.bottom = this.f56241d;
        }
    }
}
