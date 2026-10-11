package com.transsion.baselib.db.video;

import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class UGCVideoDetailPlayDao$DefaultImpls$getTypeHistoryDataOffset$$inlined$sortedByDescending$1<T> implements Comparator {
    public final int compare(T t11, T t12) {
        return ComparisonsKt.d(Long.valueOf(((UGCVideoDetailPlayBean) t12).getTimeStamp()), Long.valueOf(((UGCVideoDetailPlayBean) t11).getTimeStamp()));
    }
}
