/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.pager;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import androidx.recyclerview.widget.n;
import com.transsion.shorttv_pugc.base.pager.PagerLayoutManager;
import gt.a;
import kotlin.jvm.internal.Intrinsics;

public final class PagerLayoutManager$b
extends RecyclerView$r {
    final /* synthetic */ PagerLayoutManager a;

    PagerLayoutManager$b(PagerLayoutManager pagerLayoutManager) {
        this.a = pagerLayoutManager;
    }

    public void onScrollStateChanged(RecyclerView object, int n8) {
        Intrinsics.h(object, "recyclerView");
        super.onScrollStateChanged((RecyclerView)object, n8);
        object = PagerLayoutManager.P(this.a);
        PagerLayoutManager pagerLayoutManager = this.a;
        object = ((n)object).findSnapView(pagerLayoutManager);
        if (object == null) {
            return;
        }
        pagerLayoutManager = this.a;
        int n9 = pagerLayoutManager.getPosition((View)object);
        Object object2 = this.a;
        int n10 = PagerLayoutManager.N((PagerLayoutManager)object2);
        int n11 = 0;
        int n12 = 1;
        if (n10 != n8 && (n10 = PagerLayoutManager.M((PagerLayoutManager)(object2 = this.a))) != n9) {
            PagerLayoutManager.S(this.a, n8);
            PagerLayoutManager.Q(this.a, n9);
            object2 = PagerLayoutManager.O(this.a);
            if (object2 != null) {
                PagerLayoutManager pagerLayoutManager2 = this.a;
                int n13 = pagerLayoutManager2.getItemCount() - n12;
                if (n9 == n13) {
                    n13 = n12;
                } else {
                    n13 = 0;
                    pagerLayoutManager2 = null;
                }
                ((a)object2).a(n9, n13 != 0, (View)object);
            }
        }
        if (n8 == 0) {
            PagerLayoutManager.R(this.a, n9);
            a a9 = PagerLayoutManager.O(this.a);
            if (a9 != null) {
                object2 = this.a;
                n10 = ((RecyclerView$m)object2).getItemCount() - n12;
                if (n9 == n10) {
                    n11 = n12;
                }
                a9.d(n9, n11 != 0, (View)object);
            }
        }
    }
}

