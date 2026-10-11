/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class DownloadedBaseFragment$openMp4File$$inlined$sortedByDescending$1
implements Comparator {
    public final int compare(Object object, Object object2) {
        object2 = ((DownloadBean)object2).getCreateAt();
        object = ((DownloadBean)object).getCreateAt();
        return ComparisonsKt.d((Comparable)object2, (Comparable)object);
    }
}

