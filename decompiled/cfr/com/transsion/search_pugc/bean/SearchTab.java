/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.search_pugc.bean.SearchTab$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SearchTab
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final String name;
    private final String tabId;

    static {
        SearchTab$a searchTab$a = new SearchTab$a();
        CREATOR = searchTab$a;
    }

    public SearchTab() {
        this(null, null, 3, null);
    }

    public SearchTab(String string2, String string3) {
        Intrinsics.h(string2, "tabId");
        Intrinsics.h(string3, "name");
        this.tabId = string2;
        this.name = string3;
    }

    public /* synthetic */ SearchTab(String string2, String string3, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        String string4 = "";
        if (n9 != 0) {
            string2 = string4;
        }
        if ((n8 &= 2) != 0) {
            string3 = string4;
        }
        this(string2, string3);
    }

    public static /* synthetic */ SearchTab copy$default(SearchTab searchTab, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = searchTab.tabId;
        }
        if ((n8 &= 2) != 0) {
            string3 = searchTab.name;
        }
        return searchTab.copy(string2, string3);
    }

    public final String component1() {
        return this.tabId;
    }

    public final String component2() {
        return this.name;
    }

    public final SearchTab copy(String string2, String string3) {
        Intrinsics.h(string2, "tabId");
        Intrinsics.h(string3, "name");
        SearchTab searchTab = new SearchTab(string2, string3);
        return searchTab;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SearchTab;
        if (!bl2) {
            return false;
        }
        object = (SearchTab)object;
        String string2 = this.tabId;
        String string3 = ((SearchTab)object).tabId;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.name;
        object = ((SearchTab)object).name;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getName() {
        return this.name;
    }

    public final String getTabId() {
        return this.tabId;
    }

    public int hashCode() {
        int n8 = this.tabId.hashCode() * 31;
        int n9 = this.name.hashCode();
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.tabId;
        String string3 = this.name;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SearchTab(tabId=");
        stringBuilder.append(string2);
        stringBuilder.append(", name=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.tabId;
        parcel.writeString(string2);
        string2 = this.name;
        parcel.writeString(string2);
    }
}

