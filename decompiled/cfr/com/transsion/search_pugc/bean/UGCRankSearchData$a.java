/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.search_pugc.bean.HotRank;
import com.transsion.search_pugc.bean.UGCRankSearchData;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class UGCRankSearchData$a
implements Parcelable.Creator {
    public final UGCRankSearchData a(Parcel object) {
        String string2 = "parcel";
        Intrinsics.h(object, string2);
        int n8 = ((Parcel)object).readInt();
        ArrayList arrayList = new ArrayList(n8);
        for (int i8 = 0; i8 != n8; ++i8) {
            Object t8 = HotRank.CREATOR.createFromParcel((Parcel)object);
            arrayList.add(t8);
        }
        object = new UGCRankSearchData(arrayList);
        return object;
    }

    public final UGCRankSearchData[] b(int n8) {
        return new UGCRankSearchData[n8];
    }
}

