package com.transsion.ad.bidding.base;

import com.transsion.ad.monopoly.model.AdPlans;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class AbsAdBidding$fetchH5LinkIfH5Ad$2$invokeSuspend$$inlined$thenBy$1<T> implements Comparator {
    final /* synthetic */ Comparator $this_thenBy;

    public AbsAdBidding$fetchH5LinkIfH5Ad$2$invokeSuspend$$inlined$thenBy$1(Comparator comparator) {
        this.$this_thenBy = comparator;
    }

    public final int compare(T t11, T t12) {
        int compare = this.$this_thenBy.compare(t11, t12);
        if (compare != 0) {
            return compare;
        }
        int sort = ((AdPlans) t11).getSort();
        if (sort == null) {
            sort = Integer.MAX_VALUE;
        }
        int sort2 = ((AdPlans) t12).getSort();
        if (sort2 == null) {
            sort2 = Integer.MAX_VALUE;
        }
        return ComparisonsKt.d(sort, sort2);
    }
}
