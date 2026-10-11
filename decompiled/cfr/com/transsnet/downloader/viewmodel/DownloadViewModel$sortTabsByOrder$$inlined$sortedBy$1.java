/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import com.transsnet.downloader.viewmodel.DownloadViewModel;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.comparisons.ComparisonsKt;

public final class DownloadViewModel$sortTabsByOrder$$inlined$sortedBy$1
implements Comparator {
    final /* synthetic */ DownloadViewModel this$0;

    public DownloadViewModel$sortTabsByOrder$$inlined$sortedBy$1(DownloadViewModel downloadViewModel) {
        this.this$0 = downloadViewModel;
    }

    public final int compare(Object object, Object object2) {
        object = (Map.Entry)object;
        List list2 = DownloadViewModel.z(this.this$0);
        object = object.getKey();
        int n8 = list2.indexOf(object);
        int n9 = -1 >>> 1;
        if (n8 < 0) {
            n8 = n9;
        }
        object = n8;
        object2 = (Map.Entry)object2;
        List list3 = DownloadViewModel.z(this.this$0);
        object2 = object2.getKey();
        int n10 = list3.indexOf(object2);
        if (n10 >= 0) {
            n9 = n10;
        }
        object2 = n9;
        return ComparisonsKt.d((Comparable)object, (Comparable)object2);
    }
}

