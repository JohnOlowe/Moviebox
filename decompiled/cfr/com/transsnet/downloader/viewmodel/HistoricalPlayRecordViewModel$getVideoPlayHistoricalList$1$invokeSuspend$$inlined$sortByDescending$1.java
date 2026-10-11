/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import com.transsnet.downloader.bean.HistoricalPlayRecordBean;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class HistoricalPlayRecordViewModel$getVideoPlayHistoricalList$1$invokeSuspend$$inlined$sortByDescending$1
implements Comparator {
    public final int compare(Object object, Object object2) {
        object2 = ((HistoricalPlayRecordBean)object2).getUpdateTimeStamp();
        object = ((HistoricalPlayRecordBean)object).getUpdateTimeStamp();
        return ComparisonsKt.d((Comparable)object2, (Comparable)object);
    }
}

