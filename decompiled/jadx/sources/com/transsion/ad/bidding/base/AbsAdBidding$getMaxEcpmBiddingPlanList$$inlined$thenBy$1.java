package com.transsion.ad.bidding.base;

import com.transsion.ad.monopoly.model.AdPlans;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class AbsAdBidding$getMaxEcpmBiddingPlanList$$inlined$thenBy$1<T> implements Comparator {
    final /* synthetic */ Comparator $this_thenBy;

    public AbsAdBidding$getMaxEcpmBiddingPlanList$$inlined$thenBy$1(Comparator comparator) {
        this.$this_thenBy = comparator;
    }

    public final int compare(T t11, T t12) {
        int i11;
        int i12;
        int compare = this.$this_thenBy.compare(t11, t12);
        if (compare != 0) {
            return compare;
        }
        AdPlans plans = ((BiddingIntermediateMaterialBean) t11).getPlans();
        if (plans == null || (i11 = plans.getSort()) == null) {
            i11 = Integer.MAX_VALUE;
        }
        AdPlans plans2 = ((BiddingIntermediateMaterialBean) t12).getPlans();
        if (plans2 == null || (i12 = plans2.getSort()) == null) {
            i12 = Integer.MAX_VALUE;
        }
        return ComparisonsKt.d(i11, i12);
    }
}
