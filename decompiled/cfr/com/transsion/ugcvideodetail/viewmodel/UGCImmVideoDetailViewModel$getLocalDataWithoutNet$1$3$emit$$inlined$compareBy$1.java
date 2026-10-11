/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import com.transsion.baselib.db.download.DownloadBean;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class UGCImmVideoDetailViewModel$getLocalDataWithoutNet$1$3$emit$$inlined$compareBy$1
implements Comparator {
    public final int compare(Object object, Object object2) {
        object = ((DownloadBean)object).getUgcVideoPosition();
        int n8 = -1 >>> 1;
        Object object3 = n8;
        if (object == null) {
            object = object3;
        }
        object2 = ((DownloadBean)object2).getUgcVideoPosition();
        if (object2 != null) {
            object3 = object2;
        }
        return ComparisonsKt.d((Comparable)object, (Comparable)object3);
    }
}

