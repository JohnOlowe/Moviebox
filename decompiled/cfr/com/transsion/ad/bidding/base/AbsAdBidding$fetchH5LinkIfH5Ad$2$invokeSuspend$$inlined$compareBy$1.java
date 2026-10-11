/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import com.transsion.ad.monopoly.model.AdPlans;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class AbsAdBidding$fetchH5LinkIfH5Ad$2$invokeSuspend$$inlined$compareBy$1
implements Comparator {
    public final int compare(Object object, Object object2) {
        object = ((AdPlans)object).getBidEcpmCent();
        object2 = ((AdPlans)object2).getBidEcpmCent();
        return ComparisonsKt.d((Comparable)object, (Comparable)object2);
    }
}

