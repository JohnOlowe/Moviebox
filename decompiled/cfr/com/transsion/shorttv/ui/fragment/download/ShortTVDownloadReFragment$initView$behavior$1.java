/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment.download;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.AppBarLayout$Behavior;
import com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$initView$behavior$1$a;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTVDownloadReFragment$initView$behavior$1
extends AppBarLayout$Behavior {
    ShortTVDownloadReFragment$initView$behavior$1() {
        ShortTVDownloadReFragment$initView$behavior$1$a shortTVDownloadReFragment$initView$behavior$1$a = new ShortTVDownloadReFragment$initView$behavior$1$a();
        this.u0(shortTVDownloadReFragment$initView$behavior$1$a);
    }

    public void m0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int n8, int n9, int[] nArray, int n10) {
        Intrinsics.h(coordinatorLayout, "coordinatorLayout");
        Intrinsics.h(appBarLayout, "child");
        Intrinsics.h(view, "target");
        String string2 = "consumed";
        Intrinsics.h(nArray, string2);
        boolean bl = view instanceof RecyclerView;
        if (bl) {
            if (n9 > 0 && (bl = view.canScrollVertically(1))) {
                return;
            }
            if (n9 < 0 && (bl = view.canScrollVertically(-1))) {
                return;
            }
        }
        super.m0(coordinatorLayout, appBarLayout, view, n8, n9, nArray, n10);
    }
}

