/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.test;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.test.TestActivity;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import qn.a;

public final class TestActivity$b
extends RecyclerView$r {
    private int a;
    private int b;
    final /* synthetic */ TestActivity c;

    TestActivity$b(TestActivity testActivity) {
        this.c = testActivity;
    }

    public void onScrollStateChanged(RecyclerView recyclerView, int n8) {
        Intrinsics.h(recyclerView, "recyclerView");
    }

    public void onScrolled(RecyclerView object, int n8, int n9) {
        Object object2 = "recyclerView";
        Intrinsics.h(object, (String)object2);
        object = ((RecyclerView)object).getLayoutManager();
        n8 = object instanceof LinearLayoutManager;
        if (n8 != 0) {
            Object object3;
            int n10;
            object = (LinearLayoutManager)object;
            this.a = n8 = ((LinearLayoutManager)object).findLastCompletelyVisibleItemPosition();
            this.b = n8 = ((LinearLayoutManager)object).findFirstCompletelyVisibleItemPosition();
            n8 = ((LinearLayoutManager)object).findFirstVisibleItemPosition();
            int n11 = ((LinearLayoutManager)object).findLastVisibleItemPosition();
            a a9 = TestActivity.T(this.c);
            int n12 = 0;
            if (a9 != null) {
                n10 = a9.b();
            } else {
                n10 = 0;
                a9 = null;
            }
            int n13 = 1;
            if (n10 >= n8 && n10 <= n11) {
                n8 = 0;
                object2 = null;
            } else {
                n8 = n13;
            }
            n11 = ((RecyclerView$m)object).getChildCount();
            if (n11 > 0 && (object3 = TestActivity.R(this.c)) != null && (object3 = ((BaseQuickAdapter)object3).getData()) != null && (n11 = (object3 = (Collection)object3).isEmpty() ^ n13) == n13 && n8 != 0) {
                if (n9 < 0) {
                    n8 = ((RecyclerView$m)object).getChildCount();
                    n12 = n8 + -1;
                }
                object2 = ((RecyclerView$m)object).getChildAt(n12);
                if (object2 != null) {
                    int n14 = ((RecyclerView$m)object).getPosition((View)object2);
                    Object object4 = TestActivity.R(this.c);
                    if (object4 != null && (object4 = ((BaseQuickAdapter)object4).getData()) != null) {
                        object4 = (PostSubjectItem)object4.get(n14);
                    } else {
                        n9 = 0;
                        object4 = null;
                    }
                    object3 = TestActivity.T(this.c);
                    if (object3 != null) {
                        ((a)object3).s((PostSubjectItem)object4, (View)object2, n14);
                    }
                }
            }
            return;
        }
        object = new RuntimeException("Unsupported layoutManager.");
        throw object;
    }
}

