/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.view;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.n;
import kotlin.jvm.internal.Intrinsics;

public final class d
extends n {
    private final int a;

    public d(int n8) {
        this.a = n8;
    }

    private final int k(RecyclerView$m recyclerView$m, View view) {
        int n8 = view.getLeft();
        int n9 = recyclerView$m.getPaddingLeft();
        n8 -= n9;
        n9 = this.a;
        return n8 - n9;
    }

    private final int l(RecyclerView$m recyclerView$m, View view) {
        int n8 = view.getTop();
        int n9 = recyclerView$m.getPaddingTop();
        return n8 - n9;
    }

    public int[] calculateDistanceToFinalSnap(RecyclerView$m recyclerView$m, View view) {
        Intrinsics.h(recyclerView$m, "layoutManager");
        Object object = "targetView";
        Intrinsics.h(view, (String)object);
        boolean bl = recyclerView$m.canScrollHorizontally();
        int n8 = 1;
        int n9 = 2;
        if (bl) {
            object = new int[n9];
            int n10 = this.k(recyclerView$m, view);
            object[0] = n10;
            object[n8] = false;
        } else {
            bl = recyclerView$m.canScrollVertically();
            if (bl) {
                object = new int[n9];
                object[0] = false;
                int n11 = this.l(recyclerView$m, view);
                object[n8] = n11;
            } else {
                object = new int[n9];
                object[0] = false;
                object[n8] = false;
            }
        }
        return object;
    }
}

