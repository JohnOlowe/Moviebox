/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.icon;

import com.transsion.ad.bidding.icon.BiddingWrapperIconBean;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class BiddingIconAdManager$combineAndRetrieveData$$inlined$compareByDescending$1
implements Comparator {
    public final int compare(Object object, Object object2) {
        object2 = ((BiddingWrapperIconBean)object2).getEcpm();
        object = ((BiddingWrapperIconBean)object).getEcpm();
        return ComparisonsKt.d((Comparable)object2, (Comparable)object);
    }
}

