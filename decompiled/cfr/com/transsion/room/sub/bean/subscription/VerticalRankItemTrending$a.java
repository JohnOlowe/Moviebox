/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.CoverTrending;
import com.transsion.room.sub.bean.subscription.VerticalRankItemTrending;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class VerticalRankItemTrending$a
implements Parcelable.Creator {
    public final VerticalRankItemTrending a(Parcel object) {
        ArrayList<Serializable> arrayList;
        String string2 = "parcel";
        Intrinsics.h(object, string2);
        String string3 = ((Parcel)object).readString();
        String string4 = ((Parcel)object).readString();
        String string5 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        int n9 = 0;
        if (n8 == 0) {
            n8 = 0;
            string2 = null;
        } else {
            string2 = CoverTrending.CREATOR.createFromParcel((Parcel)object);
        }
        Object object2 = string2;
        object2 = (CoverTrending)((Object)string2);
        String string6 = ((Parcel)object).readString();
        int n10 = ((Parcel)object).readInt();
        n8 = ((Parcel)object).readInt();
        int n11 = 0;
        if (n8 != 0) {
            n8 = 1;
        } else {
            n8 = 0;
            string2 = null;
        }
        int n12 = ((Parcel)object).readInt();
        if (n12 == 0) {
            n12 = 0;
            arrayList = null;
        } else {
            n9 = ((Parcel)object).readInt();
            arrayList = new ArrayList<Serializable>(n9);
            while (n11 != n9) {
                Serializable serializable = ((Parcel)object).readSerializable();
                arrayList.add(serializable);
                ++n11;
            }
        }
        n11 = n8;
        object = new VerticalRankItemTrending(string3, string4, string5, (CoverTrending)object2, string6, n10, n8 != 0, arrayList);
        return object;
    }

    public final VerticalRankItemTrending[] b(int n8) {
        return new VerticalRankItemTrending[n8];
    }
}

