/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import androidx.recyclerview.widget.n;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.home.adapter.suboperate.adapter.r;
import com.transsion.home.adapter.suboperate.provider.SubRankListProvider;
import kotlin.jvm.internal.Intrinsics;

public final class SubRankListProvider$a
extends RecyclerView$r {
    final /* synthetic */ n a;
    final /* synthetic */ SubRankListProvider b;
    final /* synthetic */ RecyclerView c;

    SubRankListProvider$a(n n8, SubRankListProvider subRankListProvider, RecyclerView recyclerView) {
        this.a = n8;
        this.b = subRankListProvider;
        this.c = recyclerView;
    }

    /*
     * Enabled aggressive block sorting
     */
    public void onScrollStateChanged(RecyclerView object, int n8) {
        int n9;
        Object object2 = "recyclerView";
        Intrinsics.h(object, (String)object2);
        if (n8 != 0) return;
        Object object3 = this.a;
        object2 = ((RecyclerView)object).getLayoutManager();
        if ((object3 = ((n)object3).findSnapView((RecyclerView$m)object2)) == null) return;
        if ((object = ((RecyclerView)object).getLayoutManager()) != null) {
            n9 = ((RecyclerView$m)object).getPosition((View)object3);
        } else {
            n9 = 0;
            object = null;
        }
        object3 = SubRankListProvider.C(this.b);
        if (object3 != null) {
            ((r)object3).C1(n9);
        }
        object3 = this.b;
        SubRankListProvider.E((SubRankListProvider)object3, n9);
        if (n9 != 0) {
            object3 = SubRankListProvider.C(this.b);
            n8 = object3 != null && (object3 = ((BaseQuickAdapter)object3).getData()) != null ? object3.size() : -1;
            if (n9 != (n8 += -1)) {
                object3 = this.b;
                object2 = this.c;
                SubRankListProvider.D((SubRankListProvider)object3, (RecyclerView)object2, n9);
                return;
            }
        }
        object3 = this.c;
        ((RecyclerView)object3).scrollToPosition(n9);
    }
}

