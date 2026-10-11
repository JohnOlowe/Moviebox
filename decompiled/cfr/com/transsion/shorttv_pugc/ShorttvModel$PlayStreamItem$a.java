/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv_pugc.ShorttvModel$FirstImage;
import com.transsion.shorttv_pugc.ShorttvModel$PlayStreamItem;
import com.transsion.shorttv_pugc.ShorttvModel$StreamInfo;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class ShorttvModel$PlayStreamItem$a
implements Parcelable.Creator {
    public final ShorttvModel$PlayStreamItem a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        ArrayList arrayList = new ArrayList(n8);
        for (int i8 = 0; i8 != n8; ++i8) {
            Object t8 = ShorttvModel$StreamInfo.CREATOR.createFromParcel((Parcel)object);
            arrayList.add(t8);
        }
        object = (ShorttvModel$FirstImage)ShorttvModel$FirstImage.CREATOR.createFromParcel((Parcel)object);
        ShorttvModel$PlayStreamItem shorttvModel$PlayStreamItem = new ShorttvModel$PlayStreamItem(string2, arrayList, (ShorttvModel$FirstImage)object);
        return shorttvModel$PlayStreamItem;
    }

    public final ShorttvModel$PlayStreamItem[] b(int n8) {
        return new ShorttvModel$PlayStreamItem[n8];
    }
}

