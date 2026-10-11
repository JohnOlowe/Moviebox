/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.util;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.moviedetailapi.bean.Video;
import com.transsion.postdetail.layer.local.LocalUiType;
import com.transsion.postdetail.util.u$a;
import com.transsion.subtitle.helper.LocalVideoUiType;
import java.text.SimpleDateFormat;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

public abstract class u {
    public static final Video a(List list2) {
        boolean bl;
        Object object;
        Video video = null;
        if (list2 != null) {
            object = list2;
            object = ((Iterable)list2).iterator();
            while (bl = object.hasNext()) {
                int n8;
                int n9;
                Video video2 = (Video)object.next();
                Integer n10 = video2.getDefinition();
                if (n10 == null || (n9 = n10.intValue()) != (n8 = 3)) continue;
                video = video2;
            }
        }
        if (video == null && list2 != null) {
            object = list2;
            object = list2;
            boolean bl2 = object.isEmpty();
            bl = true;
            if ((bl2 ^= bl) == bl) {
                video = (Video)list2.get(0);
            }
        }
        return video;
    }

    public static final String b(DownloadBean object) {
        int n8;
        int n9;
        int n10;
        object = object != null && (n10 = ((DownloadBean)object).isInnerRes()) == (n9 = 1) ? (object != null && (n8 = ((DownloadBean)object).getStatus()) == (n10 = 5) ? "0" : "1") : "2";
        return object;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static final LocalVideoUiType c(LocalUiType object) {
        Intrinsics.h(object, "uiType");
        int[] nArray = u$a.b;
        int n8 = ((Enum)object).ordinal();
        n8 = nArray[n8];
        int n9 = 1;
        if (n8 == n9) return LocalVideoUiType.LAND;
        n9 = 2;
        if (n8 == n9) return LocalVideoUiType.MIDDLE;
        n9 = 3;
        if (n8 == n9) {
            return LocalVideoUiType.PORTRAIT;
        }
        object = new NoWhenBranchMatchedException();
        throw object;
    }

    public static final String d() {
        long l8 = System.currentTimeMillis();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm");
        Long l9 = l8;
        return simpleDateFormat.format(l9).toString();
    }
}

