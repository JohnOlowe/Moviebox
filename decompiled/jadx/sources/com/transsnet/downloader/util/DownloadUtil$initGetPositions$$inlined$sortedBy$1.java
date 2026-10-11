package com.transsnet.downloader.util;

import com.transsion.moviedetailapi.bean.ResourcesSeason;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class DownloadUtil$initGetPositions$$inlined$sortedBy$1<T> implements Comparator {
    public final int compare(T t11, T t12) {
        return ComparisonsKt.d(Integer.valueOf(((ResourcesSeason) t11).getSe()), Integer.valueOf(((ResourcesSeason) t12).getSe()));
    }
}
