/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideoCollection;
import kotlin.jvm.internal.Intrinsics;

public final class ShorttvModel$UGCVideoCollection$a
implements Parcelable.Creator {
    public final ShorttvModel$UGCVideoCollection a(Parcel object) {
        Integer n8;
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        int n9 = ((Parcel)object).readInt();
        int n10 = 0;
        Integer n11 = null;
        if (n9 == 0) {
            n9 = 0;
            n8 = null;
        } else {
            n9 = ((Parcel)object).readInt();
            n8 = n9;
        }
        int n12 = ((Parcel)object).readInt();
        if (n12 != 0) {
            n10 = ((Parcel)object).readInt();
            n11 = n10;
        }
        object = ((Parcel)object).readString();
        ShorttvModel$UGCVideoCollection shorttvModel$UGCVideoCollection = new ShorttvModel$UGCVideoCollection(string2, n8, n11, (String)object);
        return shorttvModel$UGCVideoCollection;
    }

    public final ShorttvModel$UGCVideoCollection[] b(int n8) {
        return new ShorttvModel$UGCVideoCollection[n8];
    }
}

