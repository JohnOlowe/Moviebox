/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import com.transsion.baselib.db.download.DownloadBean;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class UGCImmVideoDetailViewModel$getLocalDataWithoutNet$1$3$emit$$inlined$thenBy$1
implements Comparator {
    final /* synthetic */ Comparator $this_thenBy;

    public UGCImmVideoDetailViewModel$getLocalDataWithoutNet$1$3$emit$$inlined$thenBy$1(Comparator comparator) {
        this.$this_thenBy = comparator;
    }

    public final int compare(Object object, Object object2) {
        Comparator comparator = this.$this_thenBy;
        int n8 = comparator.compare(object, object2);
        if (n8 == 0) {
            int n9 = ((DownloadBean)object).getResourcePosition();
            object = n9;
            n8 = ((Number)object).intValue();
            Object object3 = null;
            if (n8 <= 0) {
                n9 = 0;
                object = null;
            }
            n8 = -1 >>> 1;
            if (object == null) {
                object = n8;
            }
            int n10 = ((DownloadBean)object2).getResourcePosition();
            object2 = n10;
            int n11 = ((Number)object2).intValue();
            if (n11 > 0) {
                object3 = object2;
            }
            if (object3 == null) {
                object3 = n8;
            }
            n8 = ComparisonsKt.d((Comparable)object, (Comparable)object3);
        }
        return n8;
    }
}

