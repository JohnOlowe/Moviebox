/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader;

import com.transsion.baselib.db.download.DownloadBean;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class DownloadManagerApi$playNow$1$invokeSuspend$$inlined$sortedBy$1
implements Comparator {
    public final int compare(Object object, Object object2) {
        object = ((DownloadBean)object).getEp();
        object2 = ((DownloadBean)object2).getEp();
        return ComparisonsKt.d((Comparable)object, (Comparable)object2);
    }
}

