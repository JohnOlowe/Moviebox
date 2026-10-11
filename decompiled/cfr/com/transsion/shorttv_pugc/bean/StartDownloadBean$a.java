/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv_pugc.bean.StartDownloadBean;
import kotlin.jvm.internal.Intrinsics;

public final class StartDownloadBean$a
implements Parcelable.Creator {
    public final StartDownloadBean a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            boolean bl = false;
            object = null;
        } else {
            int n9 = ((Parcel)object).readInt();
            object = n9;
        }
        StartDownloadBean startDownloadBean = new StartDownloadBean(string2, string3, (Integer)object);
        return startDownloadBean;
    }

    public final StartDownloadBean[] b(int n8) {
        return new StartDownloadBean[n8];
    }
}

