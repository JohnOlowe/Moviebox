/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.CategoryType;
import com.transsion.home.bean.UGCRankAllData;
import com.transsion.moviedetailapi.bean.Pager;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class UGCRankAllData$a
implements Parcelable.Creator {
    public final UGCRankAllData a(Parcel object) {
        Object object2;
        Object object3;
        ArrayList arrayList;
        Object object4 = "parcel";
        Intrinsics.h(object, (String)object4);
        int n8 = ((Parcel)object).readInt();
        int n9 = 0;
        ArrayList<Object> arrayList2 = null;
        if (n8 == 0) {
            arrayList = null;
        } else {
            n8 = ((Parcel)object).readInt();
            object3 = new ArrayList(n8);
            for (int i8 = 0; i8 != n8; ++i8) {
                object2 = CategoryType.CREATOR.createFromParcel((Parcel)object);
                ((ArrayList)object3).add(object2);
            }
            arrayList = object3;
        }
        n8 = ((Parcel)object).readInt();
        if (n8 != 0) {
            n8 = ((Parcel)object).readInt();
            arrayList2 = new ArrayList<Object>(n8);
            while (n9 != n8) {
                object3 = UGCRankAllData.class.getClassLoader();
                object3 = ((Parcel)object).readParcelable((ClassLoader)object3);
                arrayList2.add(object3);
                ++n9;
            }
        }
        String string2 = ((Parcel)object).readString();
        Object object5 = object4 = ((Parcel)object).readSerializable();
        object5 = (Pager)object4;
        String string3 = ((Parcel)object).readString();
        String string4 = ((Parcel)object).readString();
        object2 = object;
        object = new UGCRankAllData(arrayList, arrayList2, string2, (Pager)object5, string3, string4);
        return object;
    }

    public final UGCRankAllData[] b(int n8) {
        return new UGCRankAllData[n8];
    }
}

