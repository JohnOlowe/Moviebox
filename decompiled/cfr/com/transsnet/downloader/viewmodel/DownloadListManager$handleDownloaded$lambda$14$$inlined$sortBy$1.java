/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import com.transsion.baselib.db.download.DownloadBean;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class DownloadListManager$handleDownloaded$lambda$14$$inlined$sortBy$1
implements Comparator {
    public final int compare(Object object, Object object2) {
        object = ((DownloadBean)object).getEpse();
        object2 = ((DownloadBean)object2).getEpse();
        return ComparisonsKt.d((Comparable)object, (Comparable)object2);
    }
}

