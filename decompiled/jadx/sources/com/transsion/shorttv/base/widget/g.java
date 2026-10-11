package com.transsion.shorttv.base.widget;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import kotlin.jvm.internal.Intrinsics;
import r6.f;

/* compiled from: source */
public final class g extends RecyclerView.r {

    /* renamed from: a  reason: collision with root package name */
    private f f65121a;

    /* renamed from: b  reason: collision with root package name */
    private int[] f65122b;

    /* renamed from: c  reason: collision with root package name */
    private int f65123c;

    public g(f fVar) {
        this.f65121a = fVar;
    }

    private final void d(RecyclerView recyclerView) {
        RecyclerView.m layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            if (this.f65122b == null) {
                this.f65122b = new int[((StaggeredGridLayoutManager) layoutManager).Q()];
            }
            ((StaggeredGridLayoutManager) layoutManager).E(this.f65122b);
            this.f65123c = e(this.f65122b);
        } else if (layoutManager instanceof GridLayoutManager) {
            this.f65123c = ((GridLayoutManager) layoutManager).findLastCompletelyVisibleItemPosition();
        } else if (layoutManager instanceof LinearLayoutManager) {
            this.f65123c = ((LinearLayoutManager) layoutManager).findLastCompletelyVisibleItemPosition();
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
        f fVar;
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
        if (i11 == 0 && i12 > 0 && this.f65123c >= i13 - 1) {
            f fVar2 = this.f65121a;
            if (fVar2 != null) {
                loadMoreStatus = fVar2.i();
            } else {
                loadMoreStatus = null;
            }
            if (loadMoreStatus == LoadMoreStatus.Fail && (fVar = this.f65121a) != null) {
                fVar.w();
            }
        }
    }

    public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
        Intrinsics.h(recyclerView, "recyclerView");
        d(recyclerView);
    }
}
