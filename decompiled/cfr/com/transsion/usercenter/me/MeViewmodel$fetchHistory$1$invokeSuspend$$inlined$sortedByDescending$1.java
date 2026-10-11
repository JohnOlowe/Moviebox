/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me;

import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class MeViewmodel$fetchHistory$1$invokeSuspend$$inlined$sortedByDescending$1
implements Comparator {
    public final int compare(Object object, Object object2) {
        long l8;
        boolean bl = object2 instanceof VideoDetailPlayBean;
        long l9 = 0L;
        if (bl) {
            object2 = (VideoDetailPlayBean)object2;
            l8 = ((VideoDetailPlayBean)object2).getTimeStamp();
        } else {
            bl = object2 instanceof UGCVideoDetailPlayBean;
            if (bl) {
                object2 = (UGCVideoDetailPlayBean)object2;
                l8 = ((UGCVideoDetailPlayBean)object2).getTimeStamp();
            } else {
                l8 = l9;
            }
        }
        object2 = l8;
        bl = object instanceof VideoDetailPlayBean;
        if (bl) {
            object = (VideoDetailPlayBean)object;
            l9 = ((VideoDetailPlayBean)object).getTimeStamp();
        } else {
            bl = object instanceof UGCVideoDetailPlayBean;
            if (bl) {
                object = (UGCVideoDetailPlayBean)object;
                l9 = ((UGCVideoDetailPlayBean)object).getTimeStamp();
            }
        }
        object = l9;
        return ComparisonsKt.d((Comparable)object2, (Comparable)object);
    }
}

