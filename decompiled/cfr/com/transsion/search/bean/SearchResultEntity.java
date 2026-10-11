/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.search.bean.Pager;
import com.transsion.search.bean.SearchResultEntity$a;
import com.transsion.search.bean.TabItem;
import com.transsion.search.fragment.result.ResultWrapData;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SearchResultEntity
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private List convertData;
    private final Pager pager;
    private List results;
    private String tabId;
    private List tabs;

    static {
        SearchResultEntity$a searchResultEntity$a = new SearchResultEntity$a();
        CREATOR = searchResultEntity$a;
    }

    public SearchResultEntity(Pager pager, List list2, String string2, List list3, List list4) {
        Intrinsics.h(pager, "pager");
        this.pager = pager;
        this.results = list2;
        this.tabId = string2;
        this.tabs = list3;
        this.convertData = list4;
    }

    public /* synthetic */ SearchResultEntity(Pager pager, List list2, String string2, List list3, List list4, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 2;
        List list5 = n9 != 0 ? null : list2;
        int n10 = n8 & 4;
        String string3 = n10 != 0 ? null : string2;
        n10 = n8 & 8;
        List list6 = n10 != 0 ? null : list3;
        n10 = n8 & 0x10;
        List list7 = n10 != 0 ? null : list4;
        this(pager, list5, string3, list6, list7);
    }

    public static /* synthetic */ SearchResultEntity copy$default(SearchResultEntity searchResultEntity, Pager pager, List object, String object2, List object3, List object4, int n8, Object object5) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            pager = searchResultEntity.pager;
        }
        if ((n9 = n8 & 2) != 0) {
            object = searchResultEntity.results;
        }
        object5 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            object2 = searchResultEntity.tabId;
        }
        String string2 = object2;
        n10 = n8 & 8;
        if (n10 != 0) {
            object3 = searchResultEntity.tabs;
        }
        List list2 = object3;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            object4 = searchResultEntity.convertData;
        }
        List list3 = object4;
        object = searchResultEntity;
        object2 = pager;
        object3 = object5;
        object4 = string2;
        object5 = list3;
        return searchResultEntity.copy(pager, (List)object3, string2, list2, list3);
    }

    public static /* synthetic */ void getResults$annotations() {
    }

    public final Pager component1() {
        return this.pager;
    }

    public final List component2() {
        return this.results;
    }

    public final String component3() {
        return this.tabId;
    }

    public final List component4() {
        return this.tabs;
    }

    public final List component5() {
        return this.convertData;
    }

    public final SearchResultEntity copy(Pager pager, List list2, String string2, List list3, List list4) {
        Intrinsics.h(pager, "pager");
        SearchResultEntity searchResultEntity = new SearchResultEntity(pager, list2, string2, list3, list4);
        return searchResultEntity;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SearchResultEntity;
        if (!bl2) {
            return false;
        }
        object = (SearchResultEntity)object;
        Object object2 = this.pager;
        Object object3 = ((SearchResultEntity)object).pager;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.results;
        object3 = ((SearchResultEntity)object).results;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.tabId;
        object3 = ((SearchResultEntity)object).tabId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.tabs;
        object3 = ((SearchResultEntity)object).tabs;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.convertData;
        object = ((SearchResultEntity)object).convertData;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getConvertData() {
        return this.convertData;
    }

    public final Pager getPager() {
        return this.pager;
    }

    public final List getResults() {
        return this.results;
    }

    public final String getTabId() {
        return this.tabId;
    }

    public final List getTabs() {
        return this.tabs;
    }

    public int hashCode() {
        int n8;
        Pager pager = this.pager;
        int n9 = pager.hashCode() * 31;
        Object object = this.results;
        int n10 = 0;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.tabId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.tabs;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.convertData;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public final void setConvertData(List list2) {
        this.convertData = list2;
    }

    public final void setResults(List list2) {
        this.results = list2;
    }

    public final void setTabId(String string2) {
        this.tabId = string2;
    }

    public final void setTabs(List list2) {
        this.tabs = list2;
    }

    public String toString() {
        Pager pager = this.pager;
        List list2 = this.results;
        String string2 = this.tabId;
        List list3 = this.tabs;
        List list4 = this.convertData;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SearchResultEntity(pager=");
        stringBuilder.append(pager);
        stringBuilder.append(", results=");
        stringBuilder.append(list2);
        stringBuilder.append(", tabId=");
        stringBuilder.append(string2);
        stringBuilder.append(", tabs=");
        stringBuilder.append(list3);
        stringBuilder.append(", convertData=");
        stringBuilder.append(list4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Iterator iterator = this.pager;
        parcel.writeSerializable((Serializable)((Object)iterator));
        iterator = this.tabId;
        parcel.writeString((String)((Object)iterator));
        iterator = this.tabs;
        int n9 = 1;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            int n10 = iterator.size();
            parcel.writeInt(n10);
            iterator = iterator.iterator();
            while ((n10 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                TabItem tabItem = (TabItem)iterator.next();
                tabItem.writeToParcel(parcel, n8);
            }
        }
        iterator = this.convertData;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n9 = iterator.size();
            parcel.writeInt(n9);
            iterator = iterator.iterator();
            while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                ResultWrapData resultWrapData = (ResultWrapData)iterator.next();
                resultWrapData.writeToParcel(parcel, n8);
            }
        }
    }
}

