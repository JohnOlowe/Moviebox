/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import com.transsion.baselib.db.download.DownloadBean;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class DownloadListManager$handleDownloaded$$inlined$sortByDescending$1
implements Comparator {
    public final int compare(Object object, Object object2) {
        object2 = ((DownloadBean)object2).getCreateAt();
        object = ((DownloadBean)object).getCreateAt();
        return ComparisonsKt.d((Comparable)object2, (Comparable)object);
    }
}

