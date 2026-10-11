/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.search_pugc.bean.SearchSuggestItem;
import com.transsion.search_pugc.bean.UGCSearchSuggestData$a;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UGCSearchSuggestData
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final List items;
    private final String keyword;
    private final String ops;

    static {
        UGCSearchSuggestData$a uGCSearchSuggestData$a = new UGCSearchSuggestData$a();
        CREATOR = uGCSearchSuggestData$a;
    }

    public UGCSearchSuggestData() {
        this(null, null, null, 7, null);
    }

    public UGCSearchSuggestData(List list2, String string2, String string3) {
        Intrinsics.h(list2, "items");
        Intrinsics.h(string2, "keyword");
        Intrinsics.h(string3, "ops");
        this.items = list2;
        this.keyword = string2;
        this.ops = string3;
    }

    public /* synthetic */ UGCSearchSuggestData(List list2, String string2, String string3, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = CollectionsKt.l();
        }
        n9 = n8 & 2;
        String string4 = "";
        if (n9 != 0) {
            string2 = string4;
        }
        if ((n8 &= 4) != 0) {
            string3 = string4;
        }
        this(list2, string2, string3);
    }

    public static /* synthetic */ UGCSearchSuggestData copy$default(UGCSearchSuggestData uGCSearchSuggestData, List list2, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = uGCSearchSuggestData.items;
        }
        if ((n9 = n8 & 2) != 0) {
            string2 = uGCSearchSuggestData.keyword;
        }
        if ((n8 &= 4) != 0) {
            string3 = uGCSearchSuggestData.ops;
        }
        return uGCSearchSuggestData.copy(list2, string2, string3);
    }

    public final List component1() {
        return this.items;
    }

    public final String component2() {
        return this.keyword;
    }

    public final String component3() {
        return this.ops;
    }

    public final UGCSearchSuggestData copy(List list2, String string2, String string3) {
        Intrinsics.h(list2, "items");
        Intrinsics.h(string2, "keyword");
        Intrinsics.h(string3, "ops");
        UGCSearchSuggestData uGCSearchSuggestData = new UGCSearchSuggestData(list2, string2, string3);
        return uGCSearchSuggestData;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UGCSearchSuggestData;
        if (!bl2) {
            return false;
        }
        object = (UGCSearchSuggestData)object;
        Object object2 = this.items;
        Object object3 = ((UGCSearchSuggestData)object).items;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.keyword;
        object3 = ((UGCSearchSuggestData)object).keyword;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ops;
        object = ((UGCSearchSuggestData)object).ops;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getItems() {
        return this.items;
    }

    public final String getKeyword() {
        return this.keyword;
    }

    public final String getOps() {
        return this.ops;
    }

    public int hashCode() {
        int n8 = ((Object)this.items).hashCode() * 31;
        int n9 = this.keyword.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.ops.hashCode();
        return n8 + n9;
    }

    public String toString() {
        List list2 = this.items;
        String string2 = this.keyword;
        String string3 = this.ops;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCSearchSuggestData(items=");
        stringBuilder.append(list2);
        stringBuilder.append(", keyword=");
        stringBuilder.append(string2);
        stringBuilder.append(", ops=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.items;
        int n9 = object.size();
        parcel.writeInt(n9);
        object = object.iterator();
        while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
            SearchSuggestItem searchSuggestItem = (SearchSuggestItem)object.next();
            searchSuggestItem.writeToParcel(parcel, n8);
        }
        String string2 = this.keyword;
        parcel.writeString(string2);
        string2 = this.ops;
        parcel.writeString(string2);
    }
}

