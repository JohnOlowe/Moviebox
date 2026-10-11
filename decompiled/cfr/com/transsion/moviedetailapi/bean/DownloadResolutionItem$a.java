/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.moviedetailapi.bean.DownloadResolutionItem;
import kotlin.jvm.internal.Intrinsics;

public final class DownloadResolutionItem$a
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     */
    public final DownloadResolutionItem a(Parcel parcel) {
        void var6_7;
        DownloadResolutionItem downloadResolutionItem;
        Object object;
        Intrinsics.h(parcel, "parcel");
        int n8 = parcel.readInt();
        long l8 = parcel.readLong();
        int bl = parcel.readInt();
        if (bl != 0) {
            boolean bl2 = true;
        } else {
            boolean bl3 = false;
            object = null;
        }
        int n9 = parcel.readInt();
        object = DownloadResolutionItem.class.getClassLoader();
        parcel = parcel.readParcelable((ClassLoader)object);
        Object object2 = parcel;
        object2 = (VipInfo)((Object)parcel);
        object = downloadResolutionItem;
        downloadResolutionItem = new DownloadResolutionItem(n8, l8, (boolean)var6_7, n9, (VipInfo)object2);
        return downloadResolutionItem;
    }

    public final DownloadResolutionItem[] b(int n8) {
        return new DownloadResolutionItem[n8];
    }
}

