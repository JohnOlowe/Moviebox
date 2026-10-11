/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.filter;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.transsion.home.fragment.filter.FilterFragment;
import com.transsion.home.view.layoutmanager.OffsetGridLayoutManager;
import gl.f0;
import gl.o;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import r6.f;

public final class FilterFragment$d
extends RecyclerView$r {
    private int a;
    final /* synthetic */ FilterFragment b;
    final /* synthetic */ View c;

    FilterFragment$d(FilterFragment filterFragment, View view) {
        this.b = filterFragment;
        this.c = view;
    }

    private final void d(RecyclerView object) {
        int n8;
        object = ((RecyclerView)object).getLayoutManager();
        Intrinsics.f(object, "null cannot be cast to non-null type com.transsion.home.view.layoutmanager.OffsetGridLayoutManager");
        this.a = n8 = ((OffsetGridLayoutManager)object).findLastCompletelyVisibleItemPosition();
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
        if (n8 == 0 && n11 > 0 && (n9 = this.a) >= (n10 += -1)) {
            object = FilterFragment.H0(this.b);
            if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                object = ((f)object).i();
            } else {
                n9 = 0;
                object = null;
            }
            LoadMoreStatus loadMoreStatus = LoadMoreStatus.Fail;
            if (object == loadMoreStatus && (object = FilterFragment.H0(this.b)) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                ((f)object).w();
            }
        }
    }

    public void onScrolled(RecyclerView recyclerView, int n8, int n9) {
        int n10;
        Object object = "recyclerView";
        Intrinsics.h(recyclerView, (String)object);
        n8 = recyclerView.computeVerticalScrollOffset();
        Object object2 = this.c;
        n9 = ((View)object2).getMeasuredHeight();
        Object object3 = FilterFragment.G0(this.b);
        if (object3 == null) {
            Intrinsics.z("channelView");
            n10 = 0;
            object3 = null;
        }
        if (n8 > (n9 -= (n10 = ((View)object3).getMeasuredHeight()))) {
            object = (o)this.b.getMViewBinding();
            if (object != null && (object = ((o)object).b) != null && (object = ((f0)object).c) != null) {
                jg.c.k((View)object);
            }
            if ((object = (o)this.b.getMViewBinding()) != null && (object = ((o)object).b) != null) {
                object2 = this.b;
                object = ((f0)object).c;
                object3 = "llTabFilter";
                Intrinsics.g(object, (String)object3);
                jg.c.k((View)object);
                FilterFragment.O0((FilterFragment)object2);
            }
        } else {
            object = (o)this.b.getMViewBinding();
            if (object != null && (object = ((o)object).b) != null && (object = ((f0)object).c) != null) {
                jg.c.g((View)object);
            }
        }
        this.d(recyclerView);
    }
}

