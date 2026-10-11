package com.transsion.home.fragment.hashtag;

import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
final class a extends RecyclerView.l {

    /* renamed from: a  reason: collision with root package name */
    private int f54209a;

    /* renamed from: b  reason: collision with root package name */
    private int f54210b;

    /* renamed from: c  reason: collision with root package name */
    private int f54211c;

    /* renamed from: d  reason: collision with root package name */
    private int f54212d;

    public a(int i11, int i12, int i13, int i14) {
        this.f54209a = i11;
        this.f54210b = i12;
        this.f54211c = i13;
        this.f54212d = i14;
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.y yVar) {
        boolean z10;
        int i11;
        int i12;
        Intrinsics.h(rect, "outRect");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Intrinsics.h(recyclerView, "parent");
        Intrinsics.h(yVar, "state");
        super.getItemOffsets(rect, view, recyclerView, yVar);
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        RecyclerView.m layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            int U = gridLayoutManager.U();
            int e11 = gridLayoutManager.Y().e(childAdapterPosition, U);
            if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (e11 == 0) {
                if (z10) {
                    rect.left = this.f54210b;
                    rect.right = this.f54209a;
                } else {
                    rect.left = this.f54209a;
                    rect.right = this.f54210b;
                }
            } else if (e11 != U - 1) {
                int i13 = this.f54210b;
                rect.left = i13;
                rect.right = i13;
            } else if (z10) {
                rect.left = this.f54209a;
                rect.right = this.f54210b;
            } else {
                rect.left = this.f54210b;
                rect.right = this.f54209a;
            }
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter != null) {
                i11 = adapter.getItemCount();
            } else {
                i11 = 0;
            }
            if (adapter instanceof BaseQuickAdapter) {
                if (childAdapterPosition == 0) {
                    rect.left = 0;
                    rect.right = 0;
                    rect.top = 0;
                    rect.bottom = this.f54212d / 2;
                    return;
                }
                childAdapterPosition--;
            }
            int i14 = i11 / U;
            if (i11 % U != 0) {
                i12 = 1;
            } else {
                i12 = 0;
            }
            int i15 = i14 + i12;
            int i16 = childAdapterPosition / U;
            if (i16 == 0) {
                rect.top = 0;
                rect.bottom = this.f54212d / 2;
            } else if (i16 == i15 - 1) {
                rect.top = this.f54211c / 2;
                rect.bottom = 0;
            } else {
                rect.top = this.f54211c / 2;
                rect.bottom = this.f54212d / 2;
            }
        } else if (layoutManager instanceof StaggeredGridLayoutManager) {
            ((StaggeredGridLayoutManager) layoutManager).Q();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
            int a11 = ((StaggeredGridLayoutManager.b) layoutParams).a();
            if (childAdapterPosition == 0) {
                rect.left = 0;
                rect.right = 0;
                return;
            }
            rect.bottom = a0.a(16.0f);
            if (a11 == 0) {
                rect.left = this.f54209a;
                rect.right = this.f54210b;
                return;
            }
            rect.left = this.f54210b;
            rect.right = this.f54209a;
        }
    }
}
