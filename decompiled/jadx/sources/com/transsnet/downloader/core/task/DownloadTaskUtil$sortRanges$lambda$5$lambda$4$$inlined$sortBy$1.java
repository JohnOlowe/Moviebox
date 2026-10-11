package com.transsnet.downloader.core.task;

import com.transsion.baselib.db.download.DownloadRange;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class DownloadTaskUtil$sortRanges$lambda$5$lambda$4$$inlined$sortBy$1<T> implements Comparator {
    public final int compare(T t11, T t12) {
        return ComparisonsKt.d(Long.valueOf(((DownloadRange) t11).getStart()), Long.valueOf(((DownloadRange) t12).getStart()));
    }
}
