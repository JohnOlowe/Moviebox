/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ad.ps.model.ItemDetail;
import com.transsion.ad.ps.model.RecommendInfo;
import kotlin.jvm.internal.Intrinsics;

public final class RecommendInfo$a
implements Parcelable.Creator {
    public final RecommendInfo a(Parcel parcel) {
        RecommendInfo recommendInfo;
        Object object;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        int n8 = parcel.readInt();
        if (n8 == 0) {
            n8 = 0;
            object5 = null;
        } else {
            object5 = ItemDetail.CREATOR.createFromParcel(parcel);
        }
        ItemDetail itemDetail = object5;
        itemDetail = (ItemDetail)object5;
        int n9 = parcel.readInt();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        String string7 = parcel.readString();
        String string8 = parcel.readString();
        long l8 = parcel.readLong();
        String string9 = parcel.readString();
        String string10 = parcel.readString();
        int n10 = parcel.readInt();
        String string11 = parcel.readString();
        long l9 = parcel.readLong();
        int n11 = parcel.readInt();
        int n12 = parcel.readInt();
        String string12 = parcel.readString();
        Object object6 = parcel.readString();
        n8 = parcel.readInt();
        if (n8 == 0) {
            object4 = null;
        } else {
            n8 = parcel.readInt();
            if (n8 != 0) {
                n8 = 1;
            } else {
                n8 = 0;
                object5 = null;
            }
            object4 = object5 = Boolean.valueOf(n8 != 0);
        }
        String string13 = parcel.readString();
        String string14 = parcel.readString();
        String string15 = parcel.readString();
        Object object7 = parcel.readString();
        n8 = parcel.readInt();
        if (n8 == 0) {
            object3 = null;
        } else {
            n8 = parcel.readInt();
            object3 = object5 = Integer.valueOf(n8);
        }
        String string16 = parcel.readString();
        String string17 = parcel.readString();
        String string18 = parcel.readString();
        Object object8 = parcel.readString();
        n8 = parcel.readInt();
        if (n8 == 0) {
            object2 = null;
        } else {
            n8 = parcel.readInt();
            object2 = object5 = Integer.valueOf(n8);
        }
        n8 = parcel.readInt();
        if (n8 == 0) {
            object = null;
        } else {
            n8 = parcel.readInt();
            object = object5 = Integer.valueOf(n8);
        }
        String string19 = parcel.readString();
        object5 = recommendInfo;
        String string20 = string4;
        string4 = string5;
        string5 = string6;
        string6 = string7;
        string7 = string8;
        String string21 = string9;
        string9 = string10;
        int n13 = n11;
        n11 = n12;
        String string22 = string12;
        string12 = object6;
        object6 = object4;
        object4 = string13;
        string13 = string14;
        string14 = string15;
        string15 = object7;
        object7 = object3;
        object3 = string16;
        string16 = string17;
        string17 = string18;
        string18 = object8;
        object8 = object2;
        object2 = object;
        recommendInfo = new RecommendInfo(string2, string3, itemDetail, n9, string20, string4, string5, string6, string8, l8, string21, string10, n10, string11, l9, n13, n12, string22, string12, (Boolean)object6, (String)object4, string13, string14, string15, (Integer)object7, (String)object3, string16, string17, string18, (Integer)object8, (Integer)object, string19);
        return recommendInfo;
    }

    public final RecommendInfo[] b(int n8) {
        return new RecommendInfo[n8];
    }
}

