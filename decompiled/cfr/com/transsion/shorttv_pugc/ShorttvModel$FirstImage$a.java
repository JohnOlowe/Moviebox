/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv_pugc.ShorttvModel$FirstImage;
import com.transsion.shorttv_pugc.bean.GifBean;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class ShorttvModel$FirstImage$a
implements Parcelable.Creator {
    public final ShorttvModel$FirstImage a(Parcel parcel) {
        ShorttvModel$FirstImage shorttvModel$FirstImage;
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        int n8 = parcel.readInt();
        int n9 = parcel.readInt();
        int n10 = parcel.readInt();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        Object object = parcel.readSerializable();
        Serializable serializable = object;
        serializable = (GifBean)object;
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        object = shorttvModel$FirstImage;
        shorttvModel$FirstImage = new ShorttvModel$FirstImage(string2, n8, n9, n10, string3, string4, (GifBean)serializable, string5, string6);
        return shorttvModel$FirstImage;
    }

    public final ShorttvModel$FirstImage[] b(int n8) {
        return new ShorttvModel$FirstImage[n8];
    }
}

