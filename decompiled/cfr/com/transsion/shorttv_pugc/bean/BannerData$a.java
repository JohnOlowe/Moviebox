/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.shorttv_pugc.bean.BannerData;
import com.transsion.shorttv_pugc.bean.Image;
import com.transsion.shorttv_pugc.bean.Subject;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class BannerData$a
implements Parcelable.Creator {
    public final BannerData a(Parcel parcel) {
        BannerData bannerData;
        Serializable serializable;
        Object object = parcel;
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        Object object2 = parcel.readSerializable();
        Serializable serializable2 = object2;
        serializable2 = (Image)object2;
        int n8 = parcel.readInt();
        int n9 = parcel.readInt();
        int n10 = 0;
        int n11 = 1;
        float f9 = Float.MIN_VALUE;
        int n12 = n9 != 0 ? n11 : 0;
        Object object3 = parcel.readString();
        int n13 = parcel.readInt();
        n9 = parcel.readInt();
        Object object4 = null;
        if (n9 == 0) {
            serializable = null;
        } else {
            n9 = parcel.readInt();
            if (n9 != 0) {
                n10 = n11;
            }
            object2 = n10 != 0;
            serializable = object2;
        }
        n9 = parcel.readInt();
        if (n9 != 0) {
            n9 = parcel.readInt();
            object4 = object2 = Integer.valueOf(n9);
        }
        Object object5 = parcel.readString();
        object2 = parcel.readSerializable();
        Serializable serializable3 = object2;
        serializable3 = (Subject)object2;
        object2 = BannerData.class.getClassLoader();
        object = (AdPlans)((Parcel)object).readParcelable((ClassLoader)object2);
        object2 = bannerData;
        n10 = n12;
        String string4 = object3;
        n12 = n13;
        object3 = serializable;
        Serializable serializable4 = object4;
        object4 = object5;
        serializable = serializable3;
        object5 = object;
        bannerData = new BannerData(string2, string3, (Image)serializable2, n8, n10 != 0, string4, n13, (Boolean)object3, (Integer)serializable4, (String)object4, (Subject)serializable3, (AdPlans)object);
        return bannerData;
    }

    public final BannerData[] b(int n8) {
        return new BannerData[n8];
    }
}

