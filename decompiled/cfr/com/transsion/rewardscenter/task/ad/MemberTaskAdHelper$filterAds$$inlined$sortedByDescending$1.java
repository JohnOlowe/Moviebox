/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.ad;

import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class MemberTaskAdHelper$filterAds$$inlined$sortedByDescending$1
implements Comparator {
    public final int compare(Object object, Object object2) {
        object2 = ((BiddingIntermediateMaterialBean)object2).getEcpm();
        double d9 = 0.0;
        double d10 = object2 != null ? (Double)object2 : d9;
        object2 = d10;
        if ((object = ((BiddingIntermediateMaterialBean)object).getEcpm()) != null) {
            d9 = (Double)object;
        }
        object = d9;
        return ComparisonsKt.d((Comparable)object2, (Comparable)object);
    }
}

