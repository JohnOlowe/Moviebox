/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.search_pugc.bean.SearchResultItem;
import com.transsion.search_pugc.bean.SearchTab;
import com.transsion.search_pugc.bean.SecondTab;
import com.transsion.search_pugc.bean.UGCPager;
import com.transsion.search_pugc.bean.UGCSearchResultData$a;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UGCSearchResultData
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final List _items;
    private final String ops;
    private final UGCPager pager;
    private final List secondTabs;
    private final String tabId;
    private final List tabs;

    static {
        UGCSearchResultData$a uGCSearchResultData$a = new UGCSearchResultData$a();
        CREATOR = uGCSearchResultData$a;
    }

    public UGCSearchResultData(UGCPager uGCPager, List list2, String string2, List list3, String string3, List list4) {
        Intrinsics.h(list2, "_items");
        Intrinsics.h(string2, "tabId");
        Intrinsics.h(list3, "tabs");
        Intrinsics.h(string3, "ops");
        this.pager = uGCPager;
        this._items = list2;
        this.tabId = string2;
        this.tabs = list3;
        this.ops = string3;
        this.secondTabs = list4;
    }

    public /* synthetic */ UGCSearchResultData(UGCPager uGCPager, List object, String string2, List list2, String string3, List list3, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9;
        int n10 = n8 & 1;
        if (n10 != 0) {
            n9 = 0;
            uGCPager = null;
        }
        UGCPager uGCPager2 = uGCPager;
        n9 = n8 & 2;
        if (n9 != 0) {
            object = CollectionsKt.l();
        }
        List list4 = object;
        n9 = n8 & 4;
        object = "";
        Object object2 = n9 != 0 ? object : string2;
        n9 = n8 & 8;
        if (n9 != 0) {
            list2 = CollectionsKt.l();
        }
        List list5 = list2;
        n9 = n8 & 0x10;
        Object object3 = n9 != 0 ? object : string3;
        this(uGCPager2, list4, (String)object2, list5, (String)object3, list3);
    }

    public static /* synthetic */ UGCSearchResultData copy$default(UGCSearchResultData uGCSearchResultData, UGCPager uGCPager, List object, String object2, List object3, String string2, List list2, int n8, Object object4) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            uGCPager = uGCSearchResultData.pager;
        }
        if ((n9 = n8 & 2) != 0) {
            object = uGCSearchResultData._items;
        }
        object4 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            object2 = uGCSearchResultData.tabId;
        }
        String string3 = object2;
        n10 = n8 & 8;
        if (n10 != 0) {
            object3 = uGCSearchResultData.tabs;
        }
        List list3 = object3;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            string2 = uGCSearchResultData.ops;
        }
        String string4 = string2;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            list2 = uGCSearchResultData.secondTabs;
        }
        List list4 = list2;
        object = uGCSearchResultData;
        object2 = uGCPager;
        object3 = object4;
        string2 = string3;
        list2 = list3;
        object4 = list4;
        return uGCSearchResultData.copy(uGCPager, (List)object3, string3, list3, string4, list4);
    }

    public final UGCPager component1() {
        return this.pager;
    }

    public final List component2() {
        return this._items;
    }

    public final String component3() {
        return this.tabId;
    }

    public final List component4() {
        return this.tabs;
    }

    public final String component5() {
        return this.ops;
    }

    public final List component6() {
        return this.secondTabs;
    }

    public final UGCSearchResultData copy(UGCPager uGCPager, List list2, String string2, List list3, String string3, List list4) {
        Intrinsics.h(list2, "_items");
        Intrinsics.h(string2, "tabId");
        Intrinsics.h(list3, "tabs");
        Intrinsics.h(string3, "ops");
        UGCSearchResultData uGCSearchResultData = new UGCSearchResultData(uGCPager, list2, string2, list3, string3, list4);
        return uGCSearchResultData;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UGCSearchResultData;
        if (!bl2) {
            return false;
        }
        object = (UGCSearchResultData)object;
        Object object2 = this.pager;
        Object object3 = ((UGCSearchResultData)object).pager;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this._items;
        object3 = ((UGCSearchResultData)object)._items;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.tabId;
        object3 = ((UGCSearchResultData)object).tabId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.tabs;
        object3 = ((UGCSearchResultData)object).tabs;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ops;
        object3 = ((UGCSearchResultData)object).ops;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.secondTabs;
        object = ((UGCSearchResultData)object).secondTabs;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getItems() {
        int n8;
        Iterator iterator = this._items;
        boolean bl = false;
        SearchResultItem searchResultItem = null;
        if ((iterator = (SearchResultItem)CollectionsKt.l0((List)((Object)iterator), 0)) != null) {
            iterator = ((SearchResultItem)((Object)iterator)).getOps();
        } else {
            n8 = 0;
            iterator = null;
        }
        if (iterator == null || (n8 = iterator.length()) == 0) {
            iterator = ((Iterable)this._items).iterator();
            while (bl = iterator.hasNext()) {
                searchResultItem = (SearchResultItem)iterator.next();
                String string2 = this.ops;
                searchResultItem.setOps(string2);
            }
        }
        return this._items;
    }

    public final String getOps() {
        return this.ops;
    }

    public final UGCPager getPager() {
        return this.pager;
    }

    public final List getSecondTabs() {
        return this.secondTabs;
    }

    public final String getTabId() {
        return this.tabId;
    }

    public final List getTabs() {
        return this.tabs;
    }

    public final List get_items() {
        return this._items;
    }

    public int hashCode() {
        int n8;
        UGCPager uGCPager = this.pager;
        int n9 = 0;
        if (uGCPager == null) {
            n8 = 0;
            uGCPager = null;
        } else {
            n8 = uGCPager.hashCode();
        }
        n8 *= 31;
        int n10 = ((Object)this._items).hashCode();
        n8 = (n8 + n10) * 31;
        n10 = this.tabId.hashCode();
        n8 = (n8 + n10) * 31;
        n10 = ((Object)this.tabs).hashCode();
        n8 = (n8 + n10) * 31;
        n10 = this.ops.hashCode();
        n8 = (n8 + n10) * 31;
        List list2 = this.secondTabs;
        if (list2 != null) {
            n9 = ((Object)list2).hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        UGCPager uGCPager = this.pager;
        List list2 = this._items;
        String string2 = this.tabId;
        List list3 = this.tabs;
        String string3 = this.ops;
        List list4 = this.secondTabs;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCSearchResultData(pager=");
        stringBuilder.append(uGCPager);
        stringBuilder.append(", _items=");
        stringBuilder.append(list2);
        stringBuilder.append(", tabId=");
        stringBuilder.append(string2);
        stringBuilder.append(", tabs=");
        stringBuilder.append(list3);
        stringBuilder.append(", ops=");
        stringBuilder.append(string3);
        stringBuilder.append(", secondTabs=");
        stringBuilder.append(list4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Parcelable parcelable;
        Intrinsics.h(parcel, "dest");
        Iterator iterator = this.pager;
        int n9 = 1;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((UGCPager)((Object)iterator)).writeToParcel(parcel, n8);
        }
        iterator = this._items;
        int n10 = iterator.size();
        parcel.writeInt(n10);
        iterator = iterator.iterator();
        while ((n10 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
            parcelable = (SearchResultItem)iterator.next();
            ((SearchResultItem)parcelable).writeToParcel(parcel, n8);
        }
        iterator = this.tabId;
        parcel.writeString((String)((Object)iterator));
        iterator = this.tabs;
        n10 = iterator.size();
        parcel.writeInt(n10);
        iterator = iterator.iterator();
        while ((n10 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
            parcelable = (SearchTab)iterator.next();
            ((SearchTab)parcelable).writeToParcel(parcel, n8);
        }
        iterator = this.ops;
        parcel.writeString((String)((Object)iterator));
        iterator = this.secondTabs;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n9 = iterator.size();
            parcel.writeInt(n9);
            iterator = iterator.iterator();
            while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                SecondTab secondTab = (SecondTab)iterator.next();
                secondTab.writeToParcel(parcel, n8);
            }
        }
    }
}

