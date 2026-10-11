/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.BannerData;
import com.transsion.home.bean.CustomData;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class CustomData$a
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     */
    public final CustomData a(Parcel object) {
        ArrayList arrayList;
        Boolean bl;
        String string2 = "parcel";
        Intrinsics.h(object, string2);
        int n8 = ((Parcel)object).readInt();
        int bl2 = ((Parcel)object).readInt();
        int n9 = 0;
        Integer n10 = null;
        if (bl2 == 0) {
            boolean bl3 = false;
            bl = null;
        } else {
            void var4_9;
            int n11 = ((Parcel)object).readInt();
            if (n11 != 0) {
                boolean bl4 = true;
            } else {
                boolean bl5 = false;
                bl = null;
            }
            bl = (boolean)var4_9;
        }
        int n12 = ((Parcel)object).readInt();
        if (n12 == 0) {
            arrayList = null;
        } else {
            n12 = ((Parcel)object).readInt();
            arrayList = new ArrayList(n12);
            while (n9 != n12) {
                Object t8 = BannerData.CREATOR.createFromParcel((Parcel)object);
                arrayList.add(t8);
                ++n9;
            }
        }
        n9 = ((Parcel)object).readInt();
        if (n9 != 0) {
            int n13 = ((Parcel)object).readInt();
            n10 = n13;
        }
        object = new CustomData(n8, bl, arrayList, n10);
        return object;
    }

    public final CustomData[] b(int n8) {
        return new CustomData[n8];
    }
}

