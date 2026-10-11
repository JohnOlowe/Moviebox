/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.payment.lib.bean.PrePayInfo;
import kotlin.jvm.internal.Intrinsics;

public final class PrePayInfo$a
implements Parcelable.Creator {
    public final PrePayInfo a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        String string4 = ((Parcel)object).readString();
        String string5 = ((Parcel)object).readString();
        String string6 = ((Parcel)object).readString();
        String string7 = ((Parcel)object).readString();
        String string8 = ((Parcel)object).readString();
        String string9 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            boolean bl = false;
            object = null;
        } else {
            int n9 = ((Parcel)object).readInt();
            if (n9) {
                n9 = 1;
            } else {
                n9 = 0;
                object = null;
            }
            object = n9 != 0;
        }
        PrePayInfo prePayInfo = new PrePayInfo(string2, string3, string4, string5, string6, string7, string8, string9, (Boolean)object);
        return prePayInfo;
    }

    public final PrePayInfo[] b(int n8) {
        return new PrePayInfo[n8];
    }
}

