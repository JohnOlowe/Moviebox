/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.NameImage;
import kotlin.jvm.internal.Intrinsics;

public final class NameImage$a
implements Parcelable.Creator {
    public final NameImage a(Parcel parcel) {
        Integer n8;
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        int n9 = parcel.readInt();
        Integer n10 = null;
        if (n9 == 0) {
            n9 = 0;
            n8 = null;
        } else {
            n9 = parcel.readInt();
            n8 = n9;
        }
        int n11 = parcel.readInt();
        if (n11 != 0) {
            int n12 = parcel.readInt();
            n10 = n12;
        }
        NameImage nameImage = new NameImage(string2, n8, n10);
        return nameImage;
    }

    public final NameImage[] b(int n8) {
        return new NameImage[n8];
    }
}

