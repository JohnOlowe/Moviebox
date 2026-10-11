/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.nativead;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$r;
import com.transsion.ad.bidding.nativead.BiddingListManager;
import kotlin.jvm.internal.Intrinsics;

public final class BiddingListManager$a
extends RecyclerView$r {
    final /* synthetic */ BiddingListManager a;

    BiddingListManager$a(BiddingListManager biddingListManager) {
        this.a = biddingListManager;
    }

    public void onScrollStateChanged(RecyclerView object, int n8) {
        Intrinsics.h(object, "recyclerView");
        super.onScrollStateChanged((RecyclerView)object, n8);
        Object object2 = this.a;
        int n9 = BiddingListManager.i((BiddingListManager)object2);
        if (n9 == 0) {
            return;
        }
        object = ((RecyclerView)object).getLayoutManager();
        n9 = object instanceof LinearLayoutManager;
        Object object3 = null;
        if (n9 != 0) {
            object2 = object;
            object2 = (LinearLayoutManager)object;
        } else {
            n9 = 0;
            object2 = null;
        }
        if (object2 != null) {
            BiddingListManager biddingListManager = this.a;
            n9 = ((LinearLayoutManager)object2).findLastVisibleItemPosition();
            biddingListManager.E(n9);
        }
        if ((n9 = object instanceof GridLayoutManager) != 0) {
            object3 = object;
            object3 = (GridLayoutManager)object;
        }
        if (object3 != null) {
            object = this.a;
            n9 = ((LinearLayoutManager)object3).findLastVisibleItemPosition();
            ((BiddingListManager)object).E(n9);
        }
        if (n8 == 0) {
            BiddingListManager.m(this.a, true);
            object = this.a;
            int n10 = ((BiddingListManager)object).t();
            BiddingListManager biddingListManager = this.a;
            n8 = BiddingListManager.f(biddingListManager);
            if (n10 >= n8 && (n10 = ((BiddingListManager)(object = this.a)).s()) == (n8 = -1)) {
                object = this.a;
                BiddingListManager.k((BiddingListManager)object);
            } else {
                object = this.a;
                n10 = ((BiddingListManager)object).t();
                if (n10 >= (n8 = BiddingListManager.f(biddingListManager = this.a))) {
                    object = this.a;
                    n10 = ((BiddingListManager)object).t();
                    n8 = this.a.s();
                    biddingListManager = this.a;
                    if ((n10 -= n8) >= (n8 = BiddingListManager.g(biddingListManager))) {
                        object = this.a;
                        BiddingListManager.k((BiddingListManager)object);
                    }
                }
            }
        } else {
            object = this.a;
            n8 = 0;
            Object var8_9 = null;
            BiddingListManager.m((BiddingListManager)object, false);
        }
    }
}

