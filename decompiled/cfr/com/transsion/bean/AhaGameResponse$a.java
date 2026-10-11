/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.bean.AhaGameData;
import com.transsion.bean.AhaGameResponse;
import kotlin.jvm.internal.Intrinsics;

public final class AhaGameResponse$a
implements Parcelable.Creator {
    public final AhaGameResponse a(Parcel parcel) {
        Integer n8;
        Intrinsics.h(parcel, "parcel");
        int n9 = parcel.readInt();
        AhaGameData ahaGameData = null;
        if (n9 == 0) {
            n9 = 0;
            n8 = null;
        } else {
            n9 = parcel.readInt();
            n8 = n9;
        }
        String string2 = parcel.readString();
        int n10 = parcel.readInt();
        if (n10 != 0) {
            ahaGameData = AhaGameData.CREATOR.createFromParcel(parcel);
        }
        ahaGameData = ahaGameData;
        AhaGameResponse ahaGameResponse = new AhaGameResponse(n8, string2, ahaGameData);
        return ahaGameResponse;
    }

    public final AhaGameResponse[] b(int n8) {
        return new AhaGameResponse[n8];
    }
}

