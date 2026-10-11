/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.search.bean.SearchSuggestEntity$a;
import com.transsion.search.bean.SuggestEntity;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class SearchSuggestEntity
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private List items;
    private String keyword;
    private String ops;

    static {
        SearchSuggestEntity$a searchSuggestEntity$a = new SearchSuggestEntity$a();
        CREATOR = searchSuggestEntity$a;
    }

    public SearchSuggestEntity(List list2, String string2, String string3) {
        this.items = list2;
        this.keyword = string2;
        this.ops = string3;
    }

    public static /* synthetic */ SearchSuggestEntity copy$default(SearchSuggestEntity searchSuggestEntity, List list2, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = searchSuggestEntity.items;
        }
        if ((n9 = n8 & 2) != 0) {
            string2 = searchSuggestEntity.keyword;
        }
        if ((n8 &= 4) != 0) {
            string3 = searchSuggestEntity.ops;
        }
        return searchSuggestEntity.copy(list2, string2, string3);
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

    public final SearchSuggestEntity copy(List list2, String string2, String string3) {
        SearchSuggestEntity searchSuggestEntity = new SearchSuggestEntity(list2, string2, string3);
        return searchSuggestEntity;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SearchSuggestEntity;
        if (!bl2) {
            return false;
        }
        object = (SearchSuggestEntity)object;
        Object object2 = this.items;
        Object object3 = ((SearchSuggestEntity)object).items;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.keyword;
        object3 = ((SearchSuggestEntity)object).keyword;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ops;
        object = ((SearchSuggestEntity)object).ops;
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
        int n8;
        int n9;
        List list2 = this.items;
        int n10 = 0;
        if (list2 == null) {
            n9 = 0;
            list2 = null;
        } else {
            n9 = ((Object)list2).hashCode();
        }
        n9 *= 31;
        String string2 = this.keyword;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string2 = this.ops;
        if (string2 != null) {
            n10 = string2.hashCode();
        }
        return n9 + n10;
    }

    public final void setItems(List list2) {
        this.items = list2;
    }

    public final void setKeyword(String string2) {
        this.keyword = string2;
    }

    public final void setOps(String string2) {
        this.ops = string2;
    }

    public String toString() {
        List list2 = this.items;
        String string2 = this.keyword;
        String string3 = this.ops;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SearchSuggestEntity(items=");
        stringBuilder.append(list2);
        stringBuilder.append(", keyword=");
        stringBuilder.append(string2);
        stringBuilder.append(", ops=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        String string2;
        Intrinsics.h(parcel, "dest");
        Object object = this.items;
        if (object == null) {
            n8 = 0;
            string2 = null;
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            int n9 = object.size();
            parcel.writeInt(n9);
            object = object.iterator();
            while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                SuggestEntity suggestEntity = (SuggestEntity)object.next();
                suggestEntity.writeToParcel(parcel, n8);
            }
        }
        string2 = this.keyword;
        parcel.writeString(string2);
        string2 = this.ops;
        parcel.writeString(string2);
    }
}

