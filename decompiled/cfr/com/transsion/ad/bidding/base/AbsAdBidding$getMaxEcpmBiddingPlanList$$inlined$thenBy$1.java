/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.monopoly.model.AdPlans;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class AbsAdBidding$getMaxEcpmBiddingPlanList$$inlined$thenBy$1
implements Comparator {
    final /* synthetic */ Comparator $this_thenBy;

    public AbsAdBidding$getMaxEcpmBiddingPlanList$$inlined$thenBy$1(Comparator comparator) {
        this.$this_thenBy = comparator;
    }

    public final int compare(Object object, Object object2) {
        Comparator comparator = this.$this_thenBy;
        int n8 = comparator.compare(object, object2);
        if (n8 == 0) {
            object = ((BiddingIntermediateMaterialBean)object).getPlans();
            n8 = -1 >>> 1;
            if (object == null || (object = ((AdPlans)object).getSort()) == null) {
                object = n8;
            }
            object2 = ((BiddingIntermediateMaterialBean)object2).getPlans();
            if (object2 == null || (object2 = ((AdPlans)object2).getSort()) == null) {
                object2 = n8;
            }
            n8 = ComparisonsKt.d((Comparable)object, (Comparable)object2);
        }
        return n8;
    }
}

