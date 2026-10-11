package com.transsnet.downloader.viewmodel;

import com.transsion.baselib.db.download.DownloadBean;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class DownloadListManager$handleDownloaded$$inlined$sortByDescending$1<T> implements Comparator {
    public final int compare(T t11, T t12) {
        return ComparisonsKt.d(Long.valueOf(((DownloadBean) t12).getCreateAt()), Long.valueOf(((DownloadBean) t11).getCreateAt()));
    }
}
