package com.transsion.videodetail.util;

import com.transsion.videodetail.bean.VideoDetailMediaSource;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class VideoDetailUtil$getCurrentSimpleSeasonList$lambda$6$$inlined$sortBy$1<T> implements Comparator {
    public final int compare(T t11, T t12) {
        return ComparisonsKt.d(Integer.valueOf(((VideoDetailMediaSource) t11).getEp()), Integer.valueOf(((VideoDetailMediaSource) t12).getEp()));
    }
}
