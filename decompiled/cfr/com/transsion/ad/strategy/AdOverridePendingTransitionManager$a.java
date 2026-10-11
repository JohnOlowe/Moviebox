/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.strategy;

import com.transsion.ad.strategy.AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum;

public abstract class AdOverridePendingTransitionManager$a {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8 = AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum.values().length;
        int[] nArray = new int[n8];
        try {
            int n9;
            AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum adOverridePendingTransitionManager$AdOverridePendingTransitionEnum = AdOverridePendingTransitionManager$AdOverridePendingTransitionEnum.OVERRIDE_PENDING_TRANSITION_1;
            int n10 = adOverridePendingTransitionManager$AdOverridePendingTransitionEnum.ordinal();
            nArray[n10] = n9 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

