/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class AbsAdBidding$getMaxEcpmBiddingPlan$$inlined$compareBy$1
implements Comparator {
    public final int compare(Object object, Object object2) {
        object = ((BiddingIntermediateMaterialBean)object).getEcpm();
        object2 = ((BiddingIntermediateMaterialBean)object2).getEcpm();
        return ComparisonsKt.d((Comparable)object, (Comparable)object2);
    }
}

