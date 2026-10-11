/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.GridLayoutManager$c;
import androidx.recyclerview.widget.RecyclerView$m;
import com.transsion.member.view.CheckInView;

public final class CheckInView$f
extends GridLayoutManager$c {
    final /* synthetic */ CheckInView e;
    final /* synthetic */ GridLayoutManager f;

    CheckInView$f(CheckInView checkInView, GridLayoutManager gridLayoutManager) {
        this.e = checkInView;
        this.f = gridLayoutManager;
    }

    public int f(int n8) {
        int n9;
        RecyclerView$m recyclerView$m = this.e.getLayoutManager();
        if (recyclerView$m != null) {
            n9 = recyclerView$m.getItemCount();
        } else {
            recyclerView$m = this.f;
            n9 = ((GridLayoutManager)recyclerView$m).U();
        }
        int n10 = 1;
        if (n8 == (n9 -= n10)) {
            n10 = 2;
        }
        return n10;
    }
}

