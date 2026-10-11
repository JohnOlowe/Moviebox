package com.transsion.ad.bidding.base;

import com.transsion.ad.monopoly.model.AdPlans;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class AbsAdBidding$hiAdPlanDeduplication$$inlined$sortByDescending$1<T> implements Comparator {
    public final int compare(T t11, T t12) {
        double d11;
        Double bidEcpmCent = ((AdPlans) t12).getBidEcpmCent();
        double d12 = 0.0d;
        if (bidEcpmCent != null) {
            d11 = bidEcpmCent.doubleValue();
        } else {
            d11 = 0.0d;
        }
        Double valueOf = Double.valueOf(d11);
        Double bidEcpmCent2 = ((AdPlans) t11).getBidEcpmCent();
        if (bidEcpmCent2 != null) {
            d12 = bidEcpmCent2.doubleValue();
        }
        return ComparisonsKt.d(valueOf, Double.valueOf(d12));
    }
}
