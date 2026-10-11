/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.transsion.moviedetail.fragment.SubjectListFragment;
import kotlin.jvm.internal.Intrinsics;
import r6.f;

public final class SubjectListFragment$c
extends RecyclerView$r {
    private int a;
    private int b;
    final /* synthetic */ SubjectListFragment c;

    SubjectListFragment$c(SubjectListFragment subjectListFragment) {
        this.c = subjectListFragment;
    }

    private final void d(RecyclerView object) {
        int n8 = (object = ((RecyclerView)object).getLayoutManager()) instanceof LinearLayoutManager;
        if (n8 != 0) {
            int n9;
            object = (LinearLayoutManager)object;
            this.a = n8 = ((LinearLayoutManager)object).findLastCompletelyVisibleItemPosition();
            this.b = n9 = ((LinearLayoutManager)object).findFirstCompletelyVisibleItemPosition();
            return;
        }
        object = new RuntimeException("Unsupported layoutManager.");
        throw object;
    }

    public void onScrollStateChanged(RecyclerView object, int n8) {
        int n9;
        Intrinsics.h(object, "recyclerView");
        object = ((RecyclerView)object).getLayoutManager();
        int n10 = 0;
        int n11 = object != null ? ((RecyclerView$m)object).getChildCount() : 0;
        if (object != null) {
            n10 = ((RecyclerView$m)object).getItemCount();
        }
        if (n8 == 0 && n11 > 0 && (n9 = this.a) >= (n10 += -1)) {
            object = SubjectListFragment.access$getMAdapter$p(this.c);
            if (object != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                object = ((f)object).i();
            } else {
                n9 = 0;
                object = null;
            }
            LoadMoreStatus loadMoreStatus = LoadMoreStatus.Fail;
            if (object == loadMoreStatus && (object = SubjectListFragment.access$getMAdapter$p(this.c)) != null && (object = ((BaseQuickAdapter)object).h0()) != null) {
                ((f)object).w();
            }
        }
    }

    public void onScrolled(RecyclerView recyclerView, int n8, int n9) {
        Intrinsics.h(recyclerView, "recyclerView");
        this.d(recyclerView);
    }
}

