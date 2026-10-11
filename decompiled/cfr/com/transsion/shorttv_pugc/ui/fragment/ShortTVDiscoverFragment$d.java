/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.fragment;

import android.content.Context;
import androidx.recyclerview.widget.GridLayoutManager$c;
import com.transsion.shorttv.base.widget.SafeRecyclerView;
import com.transsion.shorttv_pugc.bean.Subject;
import com.transsion.shorttv_pugc.ui.fragment.ShortTVDiscoverFragment;
import ht.a;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTVDiscoverFragment$d
extends GridLayoutManager$c {
    final /* synthetic */ ShortTVDiscoverFragment e;
    final /* synthetic */ SafeRecyclerView f;

    ShortTVDiscoverFragment$d(ShortTVDiscoverFragment shortTVDiscoverFragment, SafeRecyclerView safeRecyclerView) {
        this.e = shortTVDiscoverFragment;
        this.f = safeRecyclerView;
    }

    /*
     * Unable to fully structure code
     */
    public int f(int var1_1) {
        block8: {
            var2_2 = 1;
            var3_3 = 0;
            if (var1_1 < 0) break block8;
            var4_4 = this.e.F0();
            if (var4_4 != null && (var4_4 = var4_4.getData()) != null) {
                var5_5 = var4_4.size();
            } else {
                var5_5 = 0;
                var4_4 = null;
            }
            if (var1_1 >= var5_5) break block8;
            var4_4 = this.e.F0();
            if (var4_4 == null) ** GOTO lbl-1000
            var6_6 = this.e.F0();
            if (var6_6 != null) {
                var7_7 = var6_6.a0();
            } else {
                var7_7 = 0;
                var6_6 = null;
            }
            var8_8 = (Subject)var4_4.getItem(var1_1 -= var7_7);
            if (var8_8 != null) {
                var8_8 = var8_8.getNonAdDelegate();
            } else lbl-1000:
            // 2 sources

            {
                var1_1 = 0;
                var8_8 = null;
            }
            if (var8_8 != null) {
                var3_3 = var2_2;
            }
        }
        var8_8 = this.f.getContext();
        var4_4 = "getContext(...)";
        Intrinsics.g(var8_8, (String)var4_4);
        var1_1 = (int)a.a((Context)var8_8);
        if (var1_1 == 0 || var3_3 != 0) {
            var2_2 = 2;
        }
        return var2_2;
    }
}

