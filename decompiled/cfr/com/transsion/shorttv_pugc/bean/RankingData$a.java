/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv_pugc.bean.RankingData;
import kotlin.jvm.internal.Intrinsics;

public final class RankingData$a
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     */
    public final RankingData a(Parcel parcel) {
        void var5_8;
        Integer n8;
        Intrinsics.h(parcel, "parcel");
        int n9 = parcel.readInt();
        if (n9 == 0) {
            n9 = 0;
            n8 = null;
        } else {
            n9 = parcel.readInt();
            n8 = n9;
        }
        int bl = parcel.readInt();
        if (bl != 0) {
            boolean bl2 = true;
        } else {
            boolean bl3 = false;
            parcel = null;
        }
        RankingData rankingData = new RankingData(n8, (boolean)var5_8);
        return rankingData;
    }

    public final RankingData[] b(int n8) {
        return new RankingData[n8];
    }
}

