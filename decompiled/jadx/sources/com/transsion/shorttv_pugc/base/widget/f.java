package com.transsion.shorttv_pugc.base.widget;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class f extends RecyclerView.r {

    /* renamed from: a  reason: collision with root package name */
    private r6.f f66103a;

    /* renamed from: b  reason: collision with root package name */
    private int[] f66104b;

    /* renamed from: c  reason: collision with root package name */
    private int f66105c;

    public f(r6.f fVar) {
        this.f66103a = fVar;
    }

    private final void d(RecyclerView recyclerView) {
        RecyclerView.m layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            if (this.f66104b == null) {
                this.f66104b = new int[((StaggeredGridLayoutManager) layoutManager).Q()];
            }
            ((StaggeredGridLayoutManager) layoutManager).E(this.f66104b);
            this.f66105c = e(this.f66104b);
        } else if (layoutManager instanceof GridLayoutManager) {
            this.f66105c = ((GridLayoutManager) layoutManager).findLastCompletelyVisibleItemPosition();
        } else if (layoutManager instanceof LinearLayoutManager) {
            this.f66105c = ((LinearLayoutManager) layoutManager).findLastCompletelyVisibleItemPosition();
        } else {
            throw new RuntimeException("Unsupported layoutManager.");
        }
    }

    private final int e(int[] iArr) {
        if (iArr == null) {
            return 0;
        }
        int i11 = 0;
        for (int i12 : iArr) {
            if (i12 > i11) {
                i11 = i12;
            }
        }
        return i11;
    }

    public void onScrollStateChanged(RecyclerView recyclerView, int i11) {
        int i12;
        LoadMoreStatus loadMoreStatus;
        r6.f fVar;
        Intrinsics.h(recyclerView, "recyclerView");
        RecyclerView.m layoutManager = recyclerView.getLayoutManager();
        int i13 = 0;
        if (layoutManager != null) {
            i12 = layoutManager.getChildCount();
        } else {
            i12 = 0;
        }
        if (layoutManager != null) {
            i13 = layoutManager.getItemCount();
        }
        if (i11 == 0 && i12 > 0 && this.f66105c >= i13 - 1) {
            r6.f fVar2 = this.f66103a;
            if (fVar2 != null) {
                loadMoreStatus = fVar2.i();
            } else {
                loadMoreStatus = null;
            }
            if (loadMoreStatus == LoadMoreStatus.Fail && (fVar = this.f66103a) != null) {
                fVar.w();
            }
        }
    }

    public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
        Intrinsics.h(recyclerView, "recyclerView");
        d(recyclerView);
    }
}
