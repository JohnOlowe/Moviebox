/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class UGCImmVideoDetailFragment$insertCollectionList$$inlined$sortedBy$1
implements Comparator {
    public final int compare(Object object, Object object2) {
        object = ((UGCImmVideo)object).getUgcVideo();
        int n8 = -1;
        int n9 = object != null ? ((UGCVideo)object).videoUGCPosition() : n8;
        object = n9;
        if ((object2 = ((UGCImmVideo)object2).getUgcVideo()) != null) {
            n8 = ((UGCVideo)object2).videoUGCPosition();
        }
        object2 = n8;
        return ComparisonsKt.d((Comparable)object, (Comparable)object2);
    }
}

