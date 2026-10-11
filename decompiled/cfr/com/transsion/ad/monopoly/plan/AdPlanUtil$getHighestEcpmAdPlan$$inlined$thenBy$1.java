/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.plan;

import com.transsion.ad.monopoly.model.AdPlans;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class AdPlanUtil$getHighestEcpmAdPlan$$inlined$thenBy$1
implements Comparator {
    final /* synthetic */ Comparator $this_thenBy;

    public AdPlanUtil$getHighestEcpmAdPlan$$inlined$thenBy$1(Comparator comparator) {
        this.$this_thenBy = comparator;
    }

    public final int compare(Object object, Object object2) {
        Comparator comparator = this.$this_thenBy;
        int n8 = comparator.compare(object, object2);
        if (n8 == 0) {
            object = ((AdPlans)object).getSort();
            object2 = ((AdPlans)object2).getSort();
            n8 = ComparisonsKt.d((Comparable)object, (Comparable)object2);
        }
        return n8;
    }
}

