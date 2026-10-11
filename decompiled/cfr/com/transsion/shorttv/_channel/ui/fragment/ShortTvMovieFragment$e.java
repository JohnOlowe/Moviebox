/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.ui.fragment;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.transsion.shorttv._channel.ui.fragment.ShortTvMovieFragment;
import kotlin.jvm.internal.Intrinsics;
import r6.f;

public final class ShortTvMovieFragment$e
extends RecyclerView$r {
    private int[] a;
    private int b;
    final /* synthetic */ ShortTvMovieFragment c;

    ShortTvMovieFragment$e(ShortTvMovieFragment shortTvMovieFragment) {
        this.c = shortTvMovieFragment;
    }

    private final void d(RecyclerView object) {
        block7: {
            block5: {
                int n8;
                int n9;
                block6: {
                    int n10;
                    block4: {
                        int n11;
                        n9 = (object = ((RecyclerView)object).getLayoutManager()) instanceof StaggeredGridLayoutManager;
                        if (n9 == 0) break block4;
                        Object object2 = this.a;
                        if (object2 == null) {
                            object2 = object;
                            n9 = ((StaggeredGridLayoutManager)object).Q();
                            this.a = object2 = new int[n9];
                        }
                        object = (StaggeredGridLayoutManager)object;
                        object2 = this.a;
                        ((StaggeredGridLayoutManager)object).E((int[])object2);
                        object = this.a;
                        this.b = n11 = this.e((int[])object);
                        break block5;
                    }
                    n9 = object instanceof GridLayoutManager;
                    if (n9 == 0) break block6;
                    object = (GridLayoutManager)object;
                    this.b = n10 = ((LinearLayoutManager)object).findLastCompletelyVisibleItemPosition();
                    break block5;
                }
                n9 = object instanceof LinearLayoutManager;
                if (n9 == 0) break block7;
                object = (LinearLayoutManager)object;
                this.b = n8 = ((LinearLayoutManager)object).findLastCompletelyVisibleItemPosition();
            }
            return;
        }
        object = new RuntimeException("Unsupported layoutManager.");
        throw object;
    }

    private final int e(int[] nArray) {
        if (nArray == null) {
            return 0;
        }
        int n8 = nArray.length;
        int n9 = 0;
        for (int i8 = 0; i8 < n8; ++i8) {
            int n10 = nArray[i8];
            if (n10 <= n9) continue;
            n9 = n10;
        }
        return n9;
    }

    public void onScrollStateChanged(RecyclerView object, int n8) {
        int n9;
        Intrinsics.h(object, "recyclerView");
        super.onScrollStateChanged((RecyclerView)object, n8);
        object = ((RecyclerView)object).getLayoutManager();
        int n10 = 0;
        int n11 = object != null ? ((RecyclerView$m)object).getChildCount() : 0;
        if (object != null) {
            n10 = ((RecyclerView$m)object).getItemCount();
        }
        if (n8 == 0 && n11 > 0 && (n9 = this.b) >= (n10 += -1)) {
            object = ShortTvMovieFragment.s0(this.c);
            if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                object = ((f)object).i();
            } else {
                n9 = 0;
                object = null;
            }
            LoadMoreStatus loadMoreStatus = LoadMoreStatus.Fail;
            if (object == loadMoreStatus && (object = ShortTvMovieFragment.s0(this.c)) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                ((f)object).w();
            }
        }
    }

    public void onScrolled(RecyclerView recyclerView, int n8, int n9) {
        Intrinsics.h(recyclerView, "recyclerView");
        this.d(recyclerView);
    }
}

