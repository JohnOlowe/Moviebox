package com.transsnet.downloader.viewmodel;

import com.transsnet.downloader.bean.HistoricalPlayRecordBean;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class HistoricalPlayRecordViewModel$getInnerPlayHistoricalList$1$invokeSuspend$$inlined$sortByDescending$1<T> implements Comparator {
    public final int compare(T t11, T t12) {
        return ComparisonsKt.d(((HistoricalPlayRecordBean) t12).getUpdateTimeStamp(), ((HistoricalPlayRecordBean) t11).getUpdateTimeStamp());
    }
}
