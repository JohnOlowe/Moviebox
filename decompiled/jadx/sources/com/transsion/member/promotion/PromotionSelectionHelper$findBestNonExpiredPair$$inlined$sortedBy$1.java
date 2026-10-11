package com.transsion.member.promotion;

import com.transsion.memberapi.MemberPriceItem;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class PromotionSelectionHelper$findBestNonExpiredPair$$inlined$sortedBy$1<T> implements Comparator {
    public final int compare(T t11, T t12) {
        double d11;
        Double discountPrice = ((MemberPriceItem) ((Pair) t11).getFirst()).getDiscountPrice();
        double d12 = Double.MAX_VALUE;
        if (discountPrice != null) {
            d11 = discountPrice.doubleValue();
        } else {
            d11 = Double.MAX_VALUE;
        }
        Double valueOf = Double.valueOf(d11);
        Double discountPrice2 = ((MemberPriceItem) ((Pair) t12).getFirst()).getDiscountPrice();
        if (discountPrice2 != null) {
            d12 = discountPrice2.doubleValue();
        }
        return ComparisonsKt.d(valueOf, Double.valueOf(d12));
    }
}
