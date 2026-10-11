/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class UGCVideoDetailPlayDao$DefaultImpls$getTypeHistoryDataOffset$$inlined$sortedByDescending$1
implements Comparator {
    public final int compare(Object object, Object object2) {
        object2 = ((UGCVideoDetailPlayBean)object2).getTimeStamp();
        object = ((UGCVideoDetailPlayBean)object).getTimeStamp();
        return ComparisonsKt.d((Comparable)object2, (Comparable)object);
    }
}

