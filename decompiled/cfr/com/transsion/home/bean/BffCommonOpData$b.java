/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.BffCommonOpData;
import com.transsion.moviedetailapi.bean.Cover;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class BffCommonOpData$b
implements Parcelable.Creator {
    /*
     * Enabled aggressive block sorting
     */
    public final BffCommonOpData a(Parcel parcel) {
        BffCommonOpData bffCommonOpData;
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        Object object = parcel.readSerializable();
        Serializable serializable = object;
        serializable = (Cover)object;
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        int n8 = parcel.readInt();
        if (n8 == 0) {
            n8 = 0;
            object = null;
        } else {
            n8 = parcel.readInt();
            object = n8;
        }
        Serializable serializable2 = object;
        String string6 = parcel.readString();
        object = bffCommonOpData;
        return new BffCommonOpData(string2, (Cover)serializable, string3, string4, string5, (Integer)serializable2, string6);
    }

    public final BffCommonOpData[] b(int n8) {
        return new BffCommonOpData[n8];
    }
}

