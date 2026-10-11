/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsnet.downloader.bean.StartlDownloadBean;
import kotlin.jvm.internal.Intrinsics;

public final class StartlDownloadBean$a
implements Parcelable.Creator {
    public final StartlDownloadBean a(Parcel object) {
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
        StartlDownloadBean startlDownloadBean = new StartlDownloadBean(string2, string3, (Integer)object);
        return startlDownloadBean;
    }

    public final StartlDownloadBean[] b(int n8) {
        return new StartlDownloadBean[n8];
    }
}

