/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv_pugc.bean.StartDownloadResponseBean;
import kotlin.jvm.internal.Intrinsics;

public final class StartDownloadResponseBean$a
implements Parcelable.Creator {
    public final StartDownloadResponseBean a(Parcel object) {
        Intrinsics.h(object, "parcel");
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            boolean bl = false;
            object = null;
        } else {
            int n9 = ((Parcel)object).readInt();
            object = n9;
        }
        StartDownloadResponseBean startDownloadResponseBean = new StartDownloadResponseBean((Integer)object);
        return startDownloadResponseBean;
    }

    public final StartDownloadResponseBean[] b(int n8) {
        return new StartDownloadResponseBean[n8];
    }
}

