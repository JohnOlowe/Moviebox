/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.download;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.baselib.db.download.VipInfo;
import kotlin.jvm.internal.Intrinsics;

public final class VipInfo$a
implements Parcelable.Creator {
    public final VipInfo a(Parcel parcel) {
        Integer n8;
        Integer n9;
        Intrinsics.h(parcel, "parcel");
        int n10 = parcel.readInt();
        Integer n11 = null;
        if (n10 == 0) {
            n10 = 0;
            n9 = null;
        } else {
            n10 = parcel.readInt();
            n9 = n10;
        }
        String string2 = parcel.readString();
        int n12 = parcel.readInt();
        if (n12 == 0) {
            n12 = 0;
            n8 = null;
        } else {
            n12 = parcel.readInt();
            n8 = n12;
        }
        int n13 = parcel.readInt();
        if (n13 != 0) {
            int n14 = parcel.readInt();
            n11 = n14;
        }
        VipInfo vipInfo = new VipInfo(n9, string2, n8, n11);
        return vipInfo;
    }

    public final VipInfo[] b(int n8) {
        return new VipInfo[n8];
    }
}

