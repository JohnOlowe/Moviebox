/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.search_pugc.bean.SearchSuggestItem;
import com.transsion.search_pugc.bean.UGCSearchSuggestData;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class UGCSearchSuggestData$a
implements Parcelable.Creator {
    public final UGCSearchSuggestData a(Parcel object) {
        String string2 = "parcel";
        Intrinsics.h(object, string2);
        int n8 = ((Parcel)object).readInt();
        ArrayList arrayList = new ArrayList(n8);
        UGCSearchSuggestData uGCSearchSuggestData = null;
        for (int i8 = 0; i8 != n8; ++i8) {
            Object t8 = SearchSuggestItem.CREATOR.createFromParcel((Parcel)object);
            arrayList.add(t8);
        }
        string2 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        uGCSearchSuggestData = new UGCSearchSuggestData(arrayList, string2, (String)object);
        return uGCSearchSuggestData;
    }

    public final UGCSearchSuggestData[] b(int n8) {
        return new UGCSearchSuggestData[n8];
    }
}

