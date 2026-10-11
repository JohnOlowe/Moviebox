/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.home.bean.BannerData;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.moviedetailapi.bean.Subject;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class BannerData$a
implements Parcelable.Creator {
    public final BannerData a(Parcel object) {
        BannerData bannerData;
        Serializable serializable;
        Serializable serializable2;
        boolean bl;
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        Object object2 = ((Parcel)object).readSerializable();
        Serializable serializable3 = object2;
        serializable3 = (Image)object2;
        int n8 = ((Parcel)object).readInt();
        boolean bl2 = false;
        boolean bl3 = true;
        float f9 = Float.MIN_VALUE;
        if (n8 != 0) {
            bl = bl3;
        } else {
            bl = false;
            serializable2 = null;
        }
        n8 = ((Parcel)object).readInt();
        Object object3 = null;
        if (n8 == 0) {
            bl3 = false;
            serializable = null;
            f9 = 0.0f;
        } else {
            n8 = ((Parcel)object).readInt();
            if (n8 != 0) {
                bl2 = bl3;
            }
            object2 = bl2;
            serializable = object2;
        }
        n8 = ((Parcel)object).readInt();
        if (n8 != 0) {
            n8 = ((Parcel)object).readInt();
            object3 = object2 = Integer.valueOf(n8);
        }
        String string4 = ((Parcel)object).readString();
        String string5 = ((Parcel)object).readString();
        int n9 = ((Parcel)object).readInt();
        Object object4 = object2 = ((Parcel)object).readSerializable();
        object4 = (Subject)object2;
        Object object5 = ((Parcel)object).readString();
        object2 = BannerData.class.getClassLoader();
        object = (BiddingIntermediateMaterialBean)((Parcel)object).readParcelable((ClassLoader)object2);
        object2 = bannerData;
        bl2 = bl;
        serializable2 = object3;
        object3 = string4;
        string4 = string5;
        Serializable serializable4 = object4;
        object4 = object5;
        object5 = object;
        bannerData = new BannerData(string2, string3, (Image)serializable3, bl, (Boolean)serializable, (Integer)serializable2, (String)object3, string5, n9, (Subject)serializable4, (String)object4, (BiddingIntermediateMaterialBean)object);
        return bannerData;
    }

    public final BannerData[] b(int n8) {
        return new BannerData[n8];
    }
}

