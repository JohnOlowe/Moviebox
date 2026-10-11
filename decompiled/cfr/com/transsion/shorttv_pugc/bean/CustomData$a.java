/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv_pugc.bean.BannerData;
import com.transsion.shorttv_pugc.bean.CustomData;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class CustomData$a
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     */
    public final CustomData a(Parcel object) {
        Boolean bl;
        String string2 = "parcel";
        Intrinsics.h(object, string2);
        int n8 = ((Parcel)object).readInt();
        int bl2 = ((Parcel)object).readInt();
        int n9 = 0;
        int n10 = 0;
        ArrayList arrayList = null;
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
        if (n12 != 0) {
            n10 = ((Parcel)object).readInt();
            ArrayList arrayList2 = new ArrayList(n10);
            while (n9 != n10) {
                Object t8 = BannerData.CREATOR.createFromParcel((Parcel)object);
                arrayList2.add(t8);
                ++n9;
            }
            arrayList = arrayList2;
        }
        object = new CustomData(n8, bl, arrayList);
        return object;
    }

    public final CustomData[] b(int n8) {
        return new CustomData[n8];
    }
}

