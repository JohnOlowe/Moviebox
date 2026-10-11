package com.transsion.ad.bidding.icon;

import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class BiddingIconAdManager$combineAndRetrieveData$$inlined$thenBy$1<T> implements Comparator {
    final /* synthetic */ boolean $isHiFirst$inlined;
    final /* synthetic */ Comparator $this_thenBy;

    public BiddingIconAdManager$combineAndRetrieveData$$inlined$thenBy$1(Comparator comparator, boolean z10) {
        this.$this_thenBy = comparator;
        this.$isHiFirst$inlined = z10;
    }

    public final int compare(T t11, T t12) {
        int compare = this.$this_thenBy.compare(t11, t12);
        if (compare != 0) {
            return compare;
        }
        boolean z10 = this.$isHiFirst$inlined;
        int type = ((BiddingWrapperIconBean) t11).getType();
        if (!z10) {
            type = -type;
        }
        Integer valueOf = Integer.valueOf(type);
        boolean z11 = this.$isHiFirst$inlined;
        int type2 = ((BiddingWrapperIconBean) t12).getType();
        if (!z11) {
            type2 = -type2;
        }
        return ComparisonsKt.d(valueOf, Integer.valueOf(type2));
    }
}
