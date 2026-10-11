/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.core.task;

import com.transsion.baselib.db.download.DownloadRange;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class DownloadTaskUtil$sortRanges$lambda$5$lambda$4$$inlined$sortBy$1
implements Comparator {
    public final int compare(Object object, Object object2) {
        object = ((DownloadRange)object).getStart();
        object2 = ((DownloadRange)object2).getStart();
        return ComparisonsKt.d((Comparable)object, (Comparable)object2);
    }
}

