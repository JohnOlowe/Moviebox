/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.rank;

import androidx.compose.runtime.i;
import androidx.compose.runtime.k;
import com.transsion.home.bean.CategoryType;
import com.transsion.home.bean.RankAllData;
import com.transsion.home.fragment.rank.RankAllFragment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

final class RankAllFragment$c
implements Function2 {
    final /* synthetic */ RankAllFragment a;
    final /* synthetic */ RankAllData b;

    RankAllFragment$c(RankAllFragment rankAllFragment, RankAllData rankAllData) {
        this.a = rankAllFragment;
        this.b = rankAllData;
    }

    /*
     * Unable to fully structure code
     */
    public final void a(i var1_1, int var2_2) {
        block14: {
            block15: {
                block13: {
                    var3_3 = var2_2 & 3;
                    var4_4 = 2;
                    if (var3_3 != var4_4 || (var3_3 = (int)var1_1.h()) == 0) break block13;
                    var1_1.G();
                    break block14;
                }
                var3_3 = (int)k.H();
                if (var3_3 != 0) {
                    var3_3 = -1;
                    var5_5 = "com.transsion.home.fragment.rank.RankAllFragment.initView.<anonymous>.<anonymous> (RankAllFragment.kt:134)";
                    var6_6 = 45154986;
                    k.Q(var6_6, var2_2, var3_3, (String)var5_5);
                }
                var7_7 = this.a.getArguments();
                var3_3 = 0;
                var8_8 = null;
                if (var7_7 != null) {
                    var5_5 = "defaultCategory";
                    var7_7 = var7_7.getString((String)var5_5);
                } else {
                    var2_2 = 0;
                    var7_7 = null;
                }
                if (var7_7 != null && (var4_4 = var7_7.length()) != 0) {
                    var5_5 = var7_7;
                } else {
                    var5_5 = this.b;
                    if (var5_5 != null) {
                        var5_5 = var5_5.getCurrentCategoryType();
                    } else {
                        var4_4 = 0;
                        var5_5 = null;
                    }
                }
                if (var7_7 == null || (var2_2 = var7_7.length()) == 0) break block15;
                var7_7 = this.b;
                if (var7_7 == null || (var7_7 = var7_7.getCategoryList()) == null) ** GOTO lbl-1000
                var6_6 = (var7_7 = (Iterable)var7_7) instanceof Collection;
                if (var6_6 == 0) ** GOTO lbl-1000
                var9_9 = var7_7;
                var9_9 = (Collection)var7_7;
                var6_6 = (int)var9_9.isEmpty();
                if (var6_6 == 0) lbl-1000:
                // 2 sources

                {
                    var7_7 = ((Iterable)var7_7).iterator();
                    while ((var6_6 = (int)var7_7.hasNext()) != 0) {
                        var9_9 = ((CategoryType)var7_7.next()).getType();
                        var6_6 = (int)Intrinsics.c(var9_9, var5_5);
                        if (var6_6 == 0) continue;
                        break;
                    }
                } else lbl-1000:
                // 3 sources

                {
                    if ((var7_7 = this.b) != null) {
                        var8_8 = var7_7.getCurrentCategoryType();
                    }
                    var5_5 = var8_8;
                }
            }
            var7_7 = this.a;
            var8_8 = this.b;
            if (var8_8 == null || (var8_8 = var8_8.getCategoryList()) == null) {
                var8_8 = new ArrayList();
            }
            var6_6 = 0;
            var9_9 = null;
            var7_7.i0((List)var8_8, (String)var5_5, var1_1, 0);
            var10_10 = k.H();
            if (var10_10) {
                k.P();
            }
        }
    }
}

