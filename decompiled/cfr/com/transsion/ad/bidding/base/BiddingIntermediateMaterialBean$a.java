/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.monopoly.model.AdPlans;
import kotlin.jvm.internal.Intrinsics;

public final class BiddingIntermediateMaterialBean$a
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     */
    public final BiddingIntermediateMaterialBean a(Parcel parcel) {
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean;
        Object object;
        Object object2;
        Object object3;
        Parcel parcel2 = parcel;
        Intrinsics.h(parcel, "parcel");
        int bl = parcel.readInt();
        Object object4 = null;
        if (bl == 0) {
            object3 = null;
        } else {
            double d9 = parcel.readDouble();
            object3 = object2 = Double.valueOf(d9);
        }
        object2 = BiddingIntermediateMaterialBean.class.getClassLoader();
        Object object5 = object2 = parcel2.readParcelable((ClassLoader)object2);
        object5 = (AdPlans)object2;
        int n8 = parcel.readInt();
        if (n8 == 0) {
            object = null;
        } else {
            void var4_9;
            int n9 = parcel.readInt();
            if (n9 != 0) {
                boolean bl2 = true;
            } else {
                boolean bl3 = false;
                object2 = null;
            }
            object = object2 = Boolean.valueOf((boolean)var4_9);
        }
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        int n10 = parcel.readInt();
        object2 = biddingIntermediateMaterialBean;
        object4 = object3;
        object3 = object5;
        biddingIntermediateMaterialBean = new BiddingIntermediateMaterialBean((Double)object4, (AdPlans)object5, null, null, null, null, null, (Boolean)object, string2, string3, string4, n10, 124, null);
        return biddingIntermediateMaterialBean;
    }

    public final BiddingIntermediateMaterialBean[] b(int n8) {
        return new BiddingIntermediateMaterialBean[n8];
    }
}

