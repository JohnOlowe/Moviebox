package com.transsion.usercenter.me;

import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class MeViewmodel$fetchHistory$1$invokeSuspend$$inlined$sortedByDescending$1<T> implements Comparator {
    public final int compare(T t11, T t12) {
        long j11;
        long j12 = 0;
        if (t12 instanceof VideoDetailPlayBean) {
            j11 = ((VideoDetailPlayBean) t12).getTimeStamp();
        } else if (t12 instanceof UGCVideoDetailPlayBean) {
            j11 = ((UGCVideoDetailPlayBean) t12).getTimeStamp();
        } else {
            j11 = 0;
        }
        Long valueOf = Long.valueOf(j11);
        if (t11 instanceof VideoDetailPlayBean) {
            j12 = ((VideoDetailPlayBean) t11).getTimeStamp();
        } else if (t11 instanceof UGCVideoDetailPlayBean) {
            j12 = ((UGCVideoDetailPlayBean) t11).getTimeStamp();
        }
        return ComparisonsKt.d(valueOf, Long.valueOf(j12));
    }
}
