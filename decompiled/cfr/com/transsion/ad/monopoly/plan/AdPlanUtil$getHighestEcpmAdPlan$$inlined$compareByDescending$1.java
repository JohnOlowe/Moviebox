/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.plan;

import com.transsion.ad.monopoly.model.AdPlans;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class AdPlanUtil$getHighestEcpmAdPlan$$inlined$compareByDescending$1
implements Comparator {
    public final int compare(Object object, Object object2) {
        object2 = ((AdPlans)object2).getEcpmCent();
        object = ((AdPlans)object).getEcpmCent();
        return ComparisonsKt.d((Comparable)object2, (Comparable)object);
    }
}

