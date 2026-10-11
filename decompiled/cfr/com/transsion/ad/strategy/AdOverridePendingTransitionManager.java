/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.strategy;

import com.transsion.ad.R$anim;
import com.transsion.ad.strategy.AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum;
import com.transsion.ad.strategy.AdOverridePendingTransitionManager$a;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;

public final class AdOverridePendingTransitionManager {
    public static final AdOverridePendingTransitionManager a;

    static {
        AdOverridePendingTransitionManager adOverridePendingTransitionManager;
        a = adOverridePendingTransitionManager = new AdOverridePendingTransitionManager();
    }

    private AdOverridePendingTransitionManager() {
    }

    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final Pair a(AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum object) {
        void var1_5;
        int n8;
        int n9 = -1;
        if (object == null) {
            n8 = n9;
        } else {
            int[] nArray = AdOverridePendingTransitionManager$a.a;
            n8 = ((Enum)object).ordinal();
            n8 = nArray[n8];
        }
        if (n8 == n9) return var1_5;
        n9 = 1;
        if (n8 != n9) {
            NoWhenBranchMatchedException noWhenBranchMatchedException = new NoWhenBranchMatchedException();
            throw noWhenBranchMatchedException;
        }
        n9 = R$anim.slide_in_from_top;
        Integer n10 = n9;
        int n11 = R$anim.no_anim;
        Integer n12 = n11;
        Pair pair = new Pair(n10, n12);
        return var1_5;
    }
}

