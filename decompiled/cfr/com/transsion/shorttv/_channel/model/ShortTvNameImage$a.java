/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv._channel.model.ShortTvNameImage;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvNameImage$a
implements Parcelable.Creator {
    public final ShortTvNameImage a(Parcel parcel) {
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
        ShortTvNameImage shortTvNameImage = new ShortTvNameImage(string2, n8, n10);
        return shortTvNameImage;
    }

    public final ShortTvNameImage[] b(int n8) {
        return new ShortTvNameImage[n8];
    }
}

