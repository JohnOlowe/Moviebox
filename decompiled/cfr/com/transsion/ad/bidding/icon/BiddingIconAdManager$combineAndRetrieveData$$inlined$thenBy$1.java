/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.icon;

import com.transsion.ad.bidding.icon.BiddingWrapperIconBean;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class BiddingIconAdManager$combineAndRetrieveData$$inlined$thenBy$1
implements Comparator {
    final /* synthetic */ boolean $isHiFirst$inlined;
    final /* synthetic */ Comparator $this_thenBy;

    public BiddingIconAdManager$combineAndRetrieveData$$inlined$thenBy$1(Comparator comparator, boolean bl) {
        this.$this_thenBy = comparator;
        this.$isHiFirst$inlined = bl;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final int compare(Object object, Object object2) {
        Comparator comparator = this.$this_thenBy;
        int n8 = comparator.compare(object, object2);
        if (n8 != 0) {
            return n8;
        }
        object = (BiddingWrapperIconBean)object;
        n8 = this.$isHiFirst$inlined ? 1 : 0;
        int n9 = ((BiddingWrapperIconBean)object).getType();
        if (n8 == 0) {
            n9 = -n9;
        }
        object = n9;
        object2 = (BiddingWrapperIconBean)object2;
        n8 = this.$isHiFirst$inlined ? 1 : 0;
        int n10 = ((BiddingWrapperIconBean)object2).getType();
        if (n8 == 0) {
            n10 = -n10;
        }
        object2 = n10;
        return ComparisonsKt.d((Comparable)object, (Comparable)object2);
    }
}

