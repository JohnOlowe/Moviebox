/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import com.transsion.ad.monopoly.model.AdPlans;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class AbsAdBidding$hiAdPlanDeduplication$$inlined$sortByDescending$1
implements Comparator {
    public final int compare(Object object, Object object2) {
        object2 = ((AdPlans)object2).getBidEcpmCent();
        double d9 = 0.0;
        double d10 = object2 != null ? (Double)object2 : d9;
        object2 = d10;
        if ((object = ((AdPlans)object).getBidEcpmCent()) != null) {
            d9 = (Double)object;
        }
        object = d9;
        return ComparisonsKt.d((Comparable)object2, (Comparable)object);
    }
}

