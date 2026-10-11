/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.search.bean.TabItem$a;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class TabItem
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private boolean isSelected;
    private final String name;
    private final List subs;
    private final String tabId;

    static {
        TabItem$a tabItem$a = new TabItem$a();
        CREATOR = tabItem$a;
    }

    public TabItem(String string2, String string3, List list2) {
        Intrinsics.h(string2, "tabId");
        Intrinsics.h(string3, "name");
        Intrinsics.h(list2, "subs");
        this.tabId = string2;
        this.name = string3;
        this.subs = list2;
    }

    public static /* synthetic */ TabItem copy$default(TabItem tabItem, String string2, String string3, List list2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = tabItem.tabId;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = tabItem.name;
        }
        if ((n8 &= 4) != 0) {
            list2 = tabItem.subs;
        }
        return tabItem.copy(string2, string3, list2);
    }

    public static /* synthetic */ void isSelected$annotations() {
    }

    public final String component1() {
        return this.tabId;
    }

    public final String component2() {
        return this.name;
    }

    public final List component3() {
        return this.subs;
    }

    public final TabItem copy(String string2, String string3, List list2) {
        Intrinsics.h(string2, "tabId");
        Intrinsics.h(string3, "name");
        Intrinsics.h(list2, "subs");
        TabItem tabItem = new TabItem(string2, string3, list2);
        return tabItem;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof TabItem;
        if (!bl2) {
            return false;
        }
        object = (TabItem)object;
        Object object2 = this.tabId;
        String string2 = ((TabItem)object).tabId;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.name;
        string2 = ((TabItem)object).name;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.subs;
        object = ((TabItem)object).subs;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getName() {
        return this.name;
    }

    public final List getSubs() {
        return this.subs;
    }

    public final String getTabId() {
        return this.tabId;
    }

    public int hashCode() {
        int n8 = this.tabId.hashCode() * 31;
        int n9 = this.name.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = ((Object)this.subs).hashCode();
        return n8 + n9;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setSelected(boolean bl) {
        this.isSelected = bl;
    }

    public String toString() {
        String string2 = this.tabId;
        String string3 = this.name;
        List list2 = this.subs;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TabItem(tabId=");
        stringBuilder.append(string2);
        stringBuilder.append(", name=");
        stringBuilder.append(string3);
        stringBuilder.append(", subs=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Iterator iterator = this.tabId;
        parcel.writeString((String)((Object)iterator));
        iterator = this.name;
        parcel.writeString((String)((Object)iterator));
        iterator = this.subs;
        int n9 = iterator.size();
        parcel.writeInt(n9);
        iterator = iterator.iterator();
        while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
            TabItem tabItem = (TabItem)iterator.next();
            tabItem.writeToParcel(parcel, n8);
        }
    }
}

