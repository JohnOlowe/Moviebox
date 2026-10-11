/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.pager;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$o;
import com.transsion.shorttv_pugc.base.pager.PagerLayoutManager;
import gt.a;
import kotlin.jvm.internal.Intrinsics;

public final class PagerLayoutManager$a
implements RecyclerView$o {
    final /* synthetic */ PagerLayoutManager a;

    PagerLayoutManager$a(PagerLayoutManager pagerLayoutManager) {
        this.a = pagerLayoutManager;
    }

    public void onChildViewAttachedToWindow(View view) {
        Intrinsics.h(view, "view");
        Object object = this.a;
        int n8 = ((RecyclerView$m)object).getPosition(view);
        PagerLayoutManager pagerLayoutManager = this.a;
        int n9 = pagerLayoutManager.getChildCount();
        int n10 = 1;
        if (n9 == n10 && n8 == 0 && (object = PagerLayoutManager.O(this.a)) != null) {
            ((a)object).b(view);
        }
    }

    public void onChildViewDetachedFromWindow(View view) {
        Intrinsics.h(view, "view");
        Object object = this.a;
        int n8 = PagerLayoutManager.L((PagerLayoutManager)object);
        if (n8 >= 0) {
            object = PagerLayoutManager.O(this.a);
            if (object != null) {
                PagerLayoutManager pagerLayoutManager = this.a;
                int n9 = pagerLayoutManager.getPosition(view);
                boolean bl = true;
                ((a)object).c(bl, n9, view);
            }
        } else {
            object = PagerLayoutManager.O(this.a);
            if (object != null) {
                PagerLayoutManager pagerLayoutManager = this.a;
                int n10 = pagerLayoutManager.getPosition(view);
                boolean bl = false;
                ((a)object).c(false, n10, view);
            }
        }
    }
}

