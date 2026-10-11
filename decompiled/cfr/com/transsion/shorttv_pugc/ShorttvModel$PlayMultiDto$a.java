/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv_pugc.ShorttvModel$PlayMultiDto;
import com.transsion.shorttv_pugc.ShorttvModel$PlayStreamItem;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class ShorttvModel$PlayMultiDto$a
implements Parcelable.Creator {
    public final ShorttvModel$PlayMultiDto a(Parcel object) {
        String string2 = "parcel";
        Intrinsics.h(object, string2);
        int n8 = ((Parcel)object).readInt();
        ArrayList arrayList = new ArrayList(n8);
        for (int i8 = 0; i8 != n8; ++i8) {
            Object t8 = ShorttvModel$PlayStreamItem.CREATOR.createFromParcel((Parcel)object);
            arrayList.add(t8);
        }
        object = new ShorttvModel$PlayMultiDto(arrayList);
        return object;
    }

    public final ShorttvModel$PlayMultiDto[] b(int n8) {
        return new ShorttvModel$PlayMultiDto[n8];
    }
}

