/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.activate;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ad.ps.activate.PsActivateBean;
import kotlin.jvm.internal.Intrinsics;

public final class PsActivateBean$a
implements Parcelable.Creator {
    public final PsActivateBean a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        String string4 = ((Parcel)object).readString();
        String string5 = ((Parcel)object).readString();
        String string6 = ((Parcel)object).readString();
        String string7 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            object = null;
        } else {
            double d9 = ((Parcel)object).readDouble();
            object = d9;
        }
        PsActivateBean psActivateBean = new PsActivateBean(string2, string3, string4, string5, string6, string7, (Double)object);
        return psActivateBean;
    }

    public final PsActivateBean[] b(int n8) {
        return new PsActivateBean[n8];
    }
}

