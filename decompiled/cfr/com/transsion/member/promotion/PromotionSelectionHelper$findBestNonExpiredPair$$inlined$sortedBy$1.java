/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.promotion;

import com.transsion.memberapi.MemberPriceItem;
import java.util.Comparator;
import kotlin.Pair;
import kotlin.comparisons.ComparisonsKt;

public final class PromotionSelectionHelper$findBestNonExpiredPair$$inlined$sortedBy$1
implements Comparator {
    public final int compare(Object object, Object object2) {
        object = ((MemberPriceItem)((Pair)object).getFirst()).getDiscountPrice();
        double d9 = Double.MAX_VALUE;
        double d10 = object != null ? (Double)object : d9;
        object = d10;
        if ((object2 = ((MemberPriceItem)((Pair)object2).getFirst()).getDiscountPrice()) != null) {
            d9 = (Double)object2;
        }
        object2 = d9;
        return ComparisonsKt.d((Comparable)object, (Comparable)object2);
    }
}

