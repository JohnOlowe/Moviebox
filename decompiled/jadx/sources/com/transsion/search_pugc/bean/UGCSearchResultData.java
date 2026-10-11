package com.transsion.search_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BW\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0005HÆ\u0003J[\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\b\b\u0002\u0010\u000b\u001a\u00020\b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\"\u001a\u00020#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020#HÖ\u0001J\t\u0010)\u001a\u00020\bHÖ\u0001J\u0016\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020#R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0016\u0010\u000b\u001a\u00020\b8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u001e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0013¨\u0006/"}, d2 = {"Lcom/transsion/search_pugc/bean/UGCSearchResultData;", "Landroid/os/Parcelable;", "pager", "Lcom/transsion/search_pugc/bean/UGCPager;", "_items", "", "Lcom/transsion/search_pugc/bean/SearchResultItem;", "tabId", "", "tabs", "Lcom/transsion/search_pugc/bean/SearchTab;", "ops", "secondTabs", "Lcom/transsion/search_pugc/bean/SecondTab;", "<init>", "(Lcom/transsion/search_pugc/bean/UGCPager;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "getPager", "()Lcom/transsion/search_pugc/bean/UGCPager;", "get_items", "()Ljava/util/List;", "getTabId", "()Ljava/lang/String;", "getTabs", "getOps", "getSecondTabs", "items", "getItems", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
@Keep
/* compiled from: source */
public final class UGCSearchResultData implements Parcelable {
    public static final Parcelable.Creator<UGCSearchResultData> CREATOR = new a();
    @SerializedName("items")
    private final List<SearchResultItem> _items;
    @SerializedName("ops")
    private final String ops;
    @SerializedName("pager")
    private final UGCPager pager;
    @SerializedName("secondTab")
    private final List<SecondTab> secondTabs;
    @SerializedName("tabId")
    private final String tabId;
    @SerializedName("tabs")
    private final List<SearchTab> tabs;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final UGCSearchResultData createFromParcel(Parcel parcel) {
            UGCPager uGCPager;
            Intrinsics.h(parcel, "parcel");
            ArrayList arrayList = null;
            if (parcel.readInt() == 0) {
                uGCPager = null;
            } else {
                uGCPager = UGCPager.CREATOR.createFromParcel(parcel);
            }
            UGCPager uGCPager2 = uGCPager;
            int readInt = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(readInt);
            for (int i11 = 0; i11 != readInt; i11++) {
                arrayList2.add(SearchResultItem.CREATOR.createFromParcel(parcel));
            }
            String readString = parcel.readString();
            int readInt2 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(readInt2);
            for (int i12 = 0; i12 != readInt2; i12++) {
                arrayList3.add(SearchTab.CREATOR.createFromParcel(parcel));
            }
            String readString2 = parcel.readString();
            if (parcel.readInt() != 0) {
                int readInt3 = parcel.readInt();
                arrayList = new ArrayList(readInt3);
                for (int i13 = 0; i13 != readInt3; i13++) {
                    arrayList.add(SecondTab.CREATOR.createFromParcel(parcel));
                }
            }
            return new UGCSearchResultData(uGCPager2, arrayList2, readString, arrayList3, readString2, arrayList);
        }

        /* renamed from: b */
        public final UGCSearchResultData[] newArray(int i11) {
            return new UGCSearchResultData[i11];
        }
    }

    public UGCSearchResultData(UGCPager uGCPager, List<SearchResultItem> list, String str, List<SearchTab> list2, String str2, List<SecondTab> list3) {
        Intrinsics.h(list, "_items");
        Intrinsics.h(str, "tabId");
        Intrinsics.h(list2, "tabs");
        Intrinsics.h(str2, "ops");
        this.pager = uGCPager;
        this._items = list;
        this.tabId = str;
        this.tabs = list2;
        this.ops = str2;
        this.secondTabs = list3;
    }

    public static /* synthetic */ UGCSearchResultData copy$default(UGCSearchResultData uGCSearchResultData, UGCPager uGCPager, List<SearchResultItem> list, String str, List<SearchTab> list2, String str2, List<SecondTab> list3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            uGCPager = uGCSearchResultData.pager;
        }
        if ((i11 & 2) != 0) {
            list = uGCSearchResultData._items;
        }
        List<SearchResultItem> list4 = list;
        if ((i11 & 4) != 0) {
            str = uGCSearchResultData.tabId;
        }
        String str3 = str;
        if ((i11 & 8) != 0) {
            list2 = uGCSearchResultData.tabs;
        }
        List<SearchTab> list5 = list2;
        if ((i11 & 16) != 0) {
            str2 = uGCSearchResultData.ops;
        }
        String str4 = str2;
        if ((i11 & 32) != 0) {
            list3 = uGCSearchResultData.secondTabs;
        }
        return uGCSearchResultData.copy(uGCPager, list4, str3, list5, str4, list3);
    }

    public final UGCPager component1() {
        return this.pager;
    }

    public final List<SearchResultItem> component2() {
        return this._items;
    }

    public final String component3() {
        return this.tabId;
    }

    public final List<SearchTab> component4() {
        return this.tabs;
    }

    public final String component5() {
        return this.ops;
    }

    public final List<SecondTab> component6() {
        return this.secondTabs;
    }

    public final UGCSearchResultData copy(UGCPager uGCPager, List<SearchResultItem> list, String str, List<SearchTab> list2, String str2, List<SecondTab> list3) {
        Intrinsics.h(list, "_items");
        Intrinsics.h(str, "tabId");
        Intrinsics.h(list2, "tabs");
        Intrinsics.h(str2, "ops");
        return new UGCSearchResultData(uGCPager, list, str, list2, str2, list3);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UGCSearchResultData)) {
            return false;
        }
        UGCSearchResultData uGCSearchResultData = (UGCSearchResultData) obj;
        if (Intrinsics.c(this.pager, uGCSearchResultData.pager) && Intrinsics.c(this._items, uGCSearchResultData._items) && Intrinsics.c(this.tabId, uGCSearchResultData.tabId) && Intrinsics.c(this.tabs, uGCSearchResultData.tabs) && Intrinsics.c(this.ops, uGCSearchResultData.ops) && Intrinsics.c(this.secondTabs, uGCSearchResultData.secondTabs)) {
            return true;
        }
        return false;
    }

    public final List<SearchResultItem> getItems() {
        String str;
        SearchResultItem searchResultItem = (SearchResultItem) CollectionsKt.l0(this._items, 0);
        if (searchResultItem != null) {
            str = searchResultItem.getOps();
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            for (SearchResultItem ops2 : this._items) {
                ops2.setOps(this.ops);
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

    public final List<SecondTab> getSecondTabs() {
        return this.secondTabs;
    }

    public final String getTabId() {
        return this.tabId;
    }

    public final List<SearchTab> getTabs() {
        return this.tabs;
    }

    public final List<SearchResultItem> get_items() {
        return this._items;
    }

    public int hashCode() {
        int i11;
        UGCPager uGCPager = this.pager;
        int i12 = 0;
        if (uGCPager == null) {
            i11 = 0;
        } else {
            i11 = uGCPager.hashCode();
        }
        int hashCode = ((((((((i11 * 31) + this._items.hashCode()) * 31) + this.tabId.hashCode()) * 31) + this.tabs.hashCode()) * 31) + this.ops.hashCode()) * 31;
        List<SecondTab> list = this.secondTabs;
        if (list != null) {
            i12 = list.hashCode();
        }
        return hashCode + i12;
    }

    public String toString() {
        UGCPager uGCPager = this.pager;
        List<SearchResultItem> list = this._items;
        String str = this.tabId;
        List<SearchTab> list2 = this.tabs;
        String str2 = this.ops;
        List<SecondTab> list3 = this.secondTabs;
        return "UGCSearchResultData(pager=" + uGCPager + ", _items=" + list + ", tabId=" + str + ", tabs=" + list2 + ", ops=" + str2 + ", secondTabs=" + list3 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        UGCPager uGCPager = this.pager;
        if (uGCPager == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            uGCPager.writeToParcel(parcel, i11);
        }
        List<SearchResultItem> list = this._items;
        parcel.writeInt(list.size());
        for (SearchResultItem writeToParcel : list) {
            writeToParcel.writeToParcel(parcel, i11);
        }
        parcel.writeString(this.tabId);
        List<SearchTab> list2 = this.tabs;
        parcel.writeInt(list2.size());
        for (SearchTab writeToParcel2 : list2) {
            writeToParcel2.writeToParcel(parcel, i11);
        }
        parcel.writeString(this.ops);
        List<SecondTab> list3 = this.secondTabs;
        if (list3 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list3.size());
        for (SecondTab writeToParcel3 : list3) {
            writeToParcel3.writeToParcel(parcel, i11);
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ UGCSearchResultData(com.transsion.search_pugc.bean.UGCPager r8, java.util.List r9, java.lang.String r10, java.util.List r11, java.lang.String r12, java.util.List r13, int r14, kotlin.jvm.internal.DefaultConstructorMarker r15) {
        /*
            r7 = this;
            r15 = r14 & 1
            if (r15 == 0) goto L_0x0005
            r8 = 0
        L_0x0005:
            r1 = r8
            r8 = r14 & 2
            if (r8 == 0) goto L_0x000e
            java.util.List r9 = kotlin.collections.CollectionsKt.l()
        L_0x000e:
            r2 = r9
            r8 = r14 & 4
            java.lang.String r9 = ""
            if (r8 == 0) goto L_0x0017
            r3 = r9
            goto L_0x0018
        L_0x0017:
            r3 = r10
        L_0x0018:
            r8 = r14 & 8
            if (r8 == 0) goto L_0x0020
            java.util.List r11 = kotlin.collections.CollectionsKt.l()
        L_0x0020:
            r4 = r11
            r8 = r14 & 16
            if (r8 == 0) goto L_0x0027
            r5 = r9
            goto L_0x0028
        L_0x0027:
            r5 = r12
        L_0x0028:
            r0 = r7
            r6 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.search_pugc.bean.UGCSearchResultData.<init>(com.transsion.search_pugc.bean.UGCPager, java.util.List, java.lang.String, java.util.List, java.lang.String, java.util.List, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
