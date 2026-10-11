/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.search_pugc.bean.HotWord;
import com.transsion.search_pugc.bean.UGCEveryoneSearchData$a;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UGCEveryoneSearchData
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final List hotWords;

    static {
        UGCEveryoneSearchData$a uGCEveryoneSearchData$a = new UGCEveryoneSearchData$a();
        CREATOR = uGCEveryoneSearchData$a;
    }

    public UGCEveryoneSearchData() {
        this(null, 1, null);
    }

    public UGCEveryoneSearchData(List list2) {
        Intrinsics.h(list2, "hotWords");
        this.hotWords = list2;
    }

    public /* synthetic */ UGCEveryoneSearchData(List list2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            list2 = CollectionsKt.l();
        }
        this(list2);
    }

    public static /* synthetic */ UGCEveryoneSearchData copy$default(UGCEveryoneSearchData uGCEveryoneSearchData, List list2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            list2 = uGCEveryoneSearchData.hotWords;
        }
        return uGCEveryoneSearchData.copy(list2);
    }

    public final List component1() {
        return this.hotWords;
    }

    public final UGCEveryoneSearchData copy(List list2) {
        Intrinsics.h(list2, "hotWords");
        UGCEveryoneSearchData uGCEveryoneSearchData = new UGCEveryoneSearchData(list2);
        return uGCEveryoneSearchData;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UGCEveryoneSearchData;
        if (!bl2) {
            return false;
        }
        object = (UGCEveryoneSearchData)object;
        List list2 = this.hotWords;
        object = ((UGCEveryoneSearchData)object).hotWords;
        boolean bl3 = Intrinsics.c(list2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getHotWords() {
        return this.hotWords;
    }

    public int hashCode() {
        return ((Object)this.hotWords).hashCode();
    }

    public String toString() {
        List list2 = this.hotWords;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCEveryoneSearchData(hotWords=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.hotWords;
        int n9 = object.size();
        parcel.writeInt(n9);
        object = object.iterator();
        while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
            HotWord hotWord = (HotWord)object.next();
            hotWord.writeToParcel(parcel, n8);
        }
    }
}

