package com.transsion.search.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.transsion.search.fragment.result.ResultWrapData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005HÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005HÆ\u0003JU\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00052\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005HÆ\u0001J\u0006\u0010%\u001a\u00020&J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020&HÖ\u0001J\t\u0010,\u001a\u00020\bHÖ\u0001J\u0016\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020&R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R(\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u0016¨\u00062"}, d2 = {"Lcom/transsion/search/bean/SearchResultEntity;", "Landroid/os/Parcelable;", "pager", "Lcom/transsion/search/bean/Pager;", "results", "", "Lcom/transsion/search/bean/SearchList;", "tabId", "", "tabs", "Lcom/transsion/search/bean/TabItem;", "convertData", "Lcom/transsion/search/fragment/result/ResultWrapData;", "<init>", "(Lcom/transsion/search/bean/Pager;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getPager", "()Lcom/transsion/search/bean/Pager;", "getResults$annotations", "()V", "getResults", "()Ljava/util/List;", "setResults", "(Ljava/util/List;)V", "getTabId", "()Ljava/lang/String;", "setTabId", "(Ljava/lang/String;)V", "getTabs", "setTabs", "getConvertData", "setConvertData", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class SearchResultEntity implements Parcelable {
    public static final Parcelable.Creator<SearchResultEntity> CREATOR = new a();
    private List<ResultWrapData> convertData;
    private final Pager pager;
    private List<SearchList> results;
    private String tabId;
    private List<TabItem> tabs;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final SearchResultEntity createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.h(parcel, "parcel");
            Pager pager = (Pager) parcel.readSerializable();
            String readString = parcel.readString();
            ArrayList arrayList2 = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                arrayList = new ArrayList(readInt);
                for (int i11 = 0; i11 != readInt; i11++) {
                    arrayList.add(TabItem.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() != 0) {
                int readInt2 = parcel.readInt();
                arrayList2 = new ArrayList(readInt2);
                for (int i12 = 0; i12 != readInt2; i12++) {
                    arrayList2.add(ResultWrapData.CREATOR.createFromParcel(parcel));
                }
            }
            return new SearchResultEntity(pager, (List) null, readString, arrayList, arrayList2, 2, (DefaultConstructorMarker) null);
        }

        /* renamed from: b */
        public final SearchResultEntity[] newArray(int i11) {
            return new SearchResultEntity[i11];
        }
    }

    public SearchResultEntity(Pager pager2, List<SearchList> list, String str, List<TabItem> list2, List<ResultWrapData> list3) {
        Intrinsics.h(pager2, "pager");
        this.pager = pager2;
        this.results = list;
        this.tabId = str;
        this.tabs = list2;
        this.convertData = list3;
    }

    public static /* synthetic */ SearchResultEntity copy$default(SearchResultEntity searchResultEntity, Pager pager2, List<SearchList> list, String str, List<TabItem> list2, List<ResultWrapData> list3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            pager2 = searchResultEntity.pager;
        }
        if ((i11 & 2) != 0) {
            list = searchResultEntity.results;
        }
        List<SearchList> list4 = list;
        if ((i11 & 4) != 0) {
            str = searchResultEntity.tabId;
        }
        String str2 = str;
        if ((i11 & 8) != 0) {
            list2 = searchResultEntity.tabs;
        }
        List<TabItem> list5 = list2;
        if ((i11 & 16) != 0) {
            list3 = searchResultEntity.convertData;
        }
        return searchResultEntity.copy(pager2, list4, str2, list5, list3);
    }

    public final Pager component1() {
        return this.pager;
    }

    public final List<SearchList> component2() {
        return this.results;
    }

    public final String component3() {
        return this.tabId;
    }

    public final List<TabItem> component4() {
        return this.tabs;
    }

    public final List<ResultWrapData> component5() {
        return this.convertData;
    }

    public final SearchResultEntity copy(Pager pager2, List<SearchList> list, String str, List<TabItem> list2, List<ResultWrapData> list3) {
        Intrinsics.h(pager2, "pager");
        return new SearchResultEntity(pager2, list, str, list2, list3);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchResultEntity)) {
            return false;
        }
        SearchResultEntity searchResultEntity = (SearchResultEntity) obj;
        if (Intrinsics.c(this.pager, searchResultEntity.pager) && Intrinsics.c(this.results, searchResultEntity.results) && Intrinsics.c(this.tabId, searchResultEntity.tabId) && Intrinsics.c(this.tabs, searchResultEntity.tabs) && Intrinsics.c(this.convertData, searchResultEntity.convertData)) {
            return true;
        }
        return false;
    }

    public final List<ResultWrapData> getConvertData() {
        return this.convertData;
    }

    public final Pager getPager() {
        return this.pager;
    }

    public final List<SearchList> getResults() {
        return this.results;
    }

    public final String getTabId() {
        return this.tabId;
    }

    public final List<TabItem> getTabs() {
        return this.tabs;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int hashCode = this.pager.hashCode() * 31;
        List<SearchList> list = this.results;
        int i14 = 0;
        if (list == null) {
            i11 = 0;
        } else {
            i11 = list.hashCode();
        }
        int i15 = (hashCode + i11) * 31;
        String str = this.tabId;
        if (str == null) {
            i12 = 0;
        } else {
            i12 = str.hashCode();
        }
        int i16 = (i15 + i12) * 31;
        List<TabItem> list2 = this.tabs;
        if (list2 == null) {
            i13 = 0;
        } else {
            i13 = list2.hashCode();
        }
        int i17 = (i16 + i13) * 31;
        List<ResultWrapData> list3 = this.convertData;
        if (list3 != null) {
            i14 = list3.hashCode();
        }
        return i17 + i14;
    }

    public final void setConvertData(List<ResultWrapData> list) {
        this.convertData = list;
    }

    public final void setResults(List<SearchList> list) {
        this.results = list;
    }

    public final void setTabId(String str) {
        this.tabId = str;
    }

    public final void setTabs(List<TabItem> list) {
        this.tabs = list;
    }

    public String toString() {
        Pager pager2 = this.pager;
        List<SearchList> list = this.results;
        String str = this.tabId;
        List<TabItem> list2 = this.tabs;
        List<ResultWrapData> list3 = this.convertData;
        return "SearchResultEntity(pager=" + pager2 + ", results=" + list + ", tabId=" + str + ", tabs=" + list2 + ", convertData=" + list3 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeSerializable(this.pager);
        parcel.writeString(this.tabId);
        List<TabItem> list = this.tabs;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (TabItem writeToParcel : list) {
                writeToParcel.writeToParcel(parcel, i11);
            }
        }
        List<ResultWrapData> list2 = this.convertData;
        if (list2 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list2.size());
        for (ResultWrapData writeToParcel2 : list2) {
            writeToParcel2.writeToParcel(parcel, i11);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SearchResultEntity(Pager pager2, List list, String str, List list2, List list3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(pager2, (i11 & 2) != 0 ? null : list, (i11 & 4) != 0 ? null : str, (i11 & 8) != 0 ? null : list2, (i11 & 16) != 0 ? null : list3);
    }

    public static /* synthetic */ void getResults$annotations() {
    }
}
