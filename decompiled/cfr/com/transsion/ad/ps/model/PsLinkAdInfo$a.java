/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ad.ps.model.PsLinkAdInfo;
import kotlin.jvm.internal.Intrinsics;

public final class PsLinkAdInfo$a
implements Parcelable.Creator {
    public final PsLinkAdInfo a(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        String string7 = parcel.readString();
        String string8 = parcel.readString();
        String string9 = parcel.readString();
        PsLinkAdInfo psLinkAdInfo = new PsLinkAdInfo(string2, string3, string4, string5, string6, string7, string8, string9);
        return psLinkAdInfo;
    }

    public final PsLinkAdInfo[] b(int n8) {
        return new PsLinkAdInfo[n8];
    }
}

