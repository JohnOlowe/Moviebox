/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class AbsAdBidding$getMaxEcpmBiddingPlanList$$inlined$compareByDescending$1
implements Comparator {
    public final int compare(Object object, Object object2) {
        object2 = ((BiddingIntermediateMaterialBean)object2).getEcpm();
        double d9 = Double.MIN_VALUE;
        Object object3 = d9;
        if (object2 == null) {
            object2 = object3;
        }
        object = ((BiddingIntermediateMaterialBean)object).getEcpm();
        if (object != null) {
            object3 = object;
        }
        return ComparisonsKt.d((Comparable)object2, (Comparable)object3);
    }
}

