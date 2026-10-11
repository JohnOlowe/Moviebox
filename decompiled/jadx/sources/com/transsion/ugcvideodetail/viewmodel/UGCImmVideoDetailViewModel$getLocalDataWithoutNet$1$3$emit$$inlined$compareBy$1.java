package com.transsion.ugcvideodetail.viewmodel;

import com.transsion.baselib.db.download.DownloadBean;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UGCImmVideoDetailViewModel$getLocalDataWithoutNet$1$3$emit$$inlined$compareBy$1<T> implements Comparator {
    public final int compare(T t11, T t12) {
        Integer ugcVideoPosition = ((DownloadBean) t11).getUgcVideoPosition();
        int i11 = Integer.MAX_VALUE;
        if (ugcVideoPosition == null) {
            ugcVideoPosition = Integer.MAX_VALUE;
        }
        Integer ugcVideoPosition2 = ((DownloadBean) t12).getUgcVideoPosition();
        if (ugcVideoPosition2 != null) {
            i11 = ugcVideoPosition2;
        }
        return ComparisonsKt.d(ugcVideoPosition, i11);
    }
}
