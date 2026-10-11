/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.search_pugc.bean.HotWord;
import com.transsion.search_pugc.bean.UGCEveryoneSearchData;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class UGCEveryoneSearchData$a
implements Parcelable.Creator {
    public final UGCEveryoneSearchData a(Parcel object) {
        String string2 = "parcel";
        Intrinsics.h(object, string2);
        int n8 = ((Parcel)object).readInt();
        ArrayList arrayList = new ArrayList(n8);
        for (int i8 = 0; i8 != n8; ++i8) {
            Object t8 = HotWord.CREATOR.createFromParcel((Parcel)object);
            arrayList.add(t8);
        }
        object = new UGCEveryoneSearchData(arrayList);
        return object;
    }

    public final UGCEveryoneSearchData[] b(int n8) {
        return new UGCEveryoneSearchData[n8];
    }
}

