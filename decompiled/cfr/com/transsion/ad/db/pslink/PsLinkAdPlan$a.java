/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.db.pslink;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ad.db.pslink.PsLinkAdPlan;
import kotlin.jvm.internal.Intrinsics;

public final class PsLinkAdPlan$a
implements Parcelable.Creator {
    public final PsLinkAdPlan a(Parcel parcel) {
        PsLinkAdPlan psLinkAdPlan;
        Number number;
        Number number2;
        Object object;
        Long l8;
        Intrinsics.h(parcel, "parcel");
        int n8 = parcel.readInt();
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        int n9 = parcel.readInt();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        String string7 = parcel.readString();
        int n10 = parcel.readInt();
        Long l9 = null;
        if (n10 == 0) {
            l8 = null;
        } else {
            long l10 = parcel.readLong();
            object = l10;
            l8 = object;
        }
        n10 = parcel.readInt();
        if (n10 == 0) {
            number2 = null;
        } else {
            n10 = parcel.readInt();
            object = n10;
            number2 = object;
        }
        n10 = parcel.readInt();
        if (n10 == 0) {
            number = null;
        } else {
            n10 = parcel.readInt();
            object = n10;
            number = object;
        }
        String string8 = parcel.readString();
        int n11 = parcel.readInt();
        int n12 = parcel.readInt();
        String string9 = parcel.readString();
        int n13 = parcel.readInt();
        object = psLinkAdPlan;
        l9 = l8;
        l8 = number2;
        number2 = number;
        psLinkAdPlan = new PsLinkAdPlan(n8, string2, string3, string4, n9, string5, string6, string7, l9, (Integer)((Object)l8), (Integer)number, string8, n11, n12, string9, n13);
        return psLinkAdPlan;
    }

    public final PsLinkAdPlan[] b(int n8) {
        return new PsLinkAdPlan[n8];
    }
}

