/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.CategoryType;
import com.transsion.home.bean.RankAllData;
import com.transsion.moviedetailapi.bean.Pager;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class RankAllData$a
implements Parcelable.Creator {
    public final RankAllData a(Parcel object) {
        Object object2;
        Serializable serializable;
        ArrayList arrayList;
        Object object3 = "parcel";
        Intrinsics.h(object, (String)object3);
        int n8 = ((Parcel)object).readInt();
        int n9 = 0;
        ArrayList arrayList2 = null;
        if (n8 == 0) {
            arrayList = null;
        } else {
            n8 = ((Parcel)object).readInt();
            serializable = new Serializable(n8);
            for (int i8 = 0; i8 != n8; ++i8) {
                object2 = CategoryType.CREATOR.createFromParcel((Parcel)object);
                serializable.add(object2);
            }
            arrayList = serializable;
        }
        String string2 = ((Parcel)object).readString();
        n8 = ((Parcel)object).readInt();
        if (n8 != 0) {
            n8 = ((Parcel)object).readInt();
            arrayList2 = new ArrayList(n8);
            while (n9 != n8) {
                serializable = ((Parcel)object).readSerializable();
                arrayList2.add(serializable);
                ++n9;
            }
        }
        Object object4 = object3 = ((Parcel)object).readSerializable();
        object4 = (Pager)object3;
        String string3 = ((Parcel)object).readString();
        String string4 = ((Parcel)object).readString();
        object2 = object;
        object = new RankAllData(arrayList, string2, arrayList2, (Pager)object4, string3, string4);
        return object;
    }

    public final RankAllData[] b(int n8) {
        return new RankAllData[n8];
    }
}

