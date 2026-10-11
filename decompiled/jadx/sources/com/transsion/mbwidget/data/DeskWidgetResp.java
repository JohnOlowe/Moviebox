package com.transsion.mbwidget.data;

import com.transsion.moviedetailapi.bean.Subject;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B=\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003JE\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\bHÖ\u0001R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/transsion/mbwidget/data/DeskWidgetResp;", "Ljava/io/Serializable;", "latestList", "", "Lcom/transsion/moviedetailapi/bean/Subject;", "hotList", "interestList", "searchBarText", "", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getLatestList", "()Ljava/util/List;", "setLatestList", "(Ljava/util/List;)V", "getHotList", "setHotList", "getInterestList", "setInterestList", "getSearchBarText", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "DeskWidget_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class DeskWidgetResp implements Serializable {
    private List<? extends Subject> hotList;
    private List<? extends Subject> interestList;
    private List<? extends Subject> latestList;
    private final String searchBarText;

    public DeskWidgetResp(List<? extends Subject> list, List<? extends Subject> list2, List<? extends Subject> list3, String str) {
        Intrinsics.h(list, "latestList");
        Intrinsics.h(list2, "hotList");
        Intrinsics.h(list3, "interestList");
        this.latestList = list;
        this.hotList = list2;
        this.interestList = list3;
        this.searchBarText = str;
    }

    public static /* synthetic */ DeskWidgetResp copy$default(DeskWidgetResp deskWidgetResp, List<? extends Subject> list, List<? extends Subject> list2, List<? extends Subject> list3, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = deskWidgetResp.latestList;
        }
        if ((i11 & 2) != 0) {
            list2 = deskWidgetResp.hotList;
        }
        if ((i11 & 4) != 0) {
            list3 = deskWidgetResp.interestList;
        }
        if ((i11 & 8) != 0) {
            str = deskWidgetResp.searchBarText;
        }
        return deskWidgetResp.copy(list, list2, list3, str);
    }

    public final List<Subject> component1() {
        return this.latestList;
    }

    public final List<Subject> component2() {
        return this.hotList;
    }

    public final List<Subject> component3() {
        return this.interestList;
    }

    public final String component4() {
        return this.searchBarText;
    }

    public final DeskWidgetResp copy(List<? extends Subject> list, List<? extends Subject> list2, List<? extends Subject> list3, String str) {
        Intrinsics.h(list, "latestList");
        Intrinsics.h(list2, "hotList");
        Intrinsics.h(list3, "interestList");
        return new DeskWidgetResp(list, list2, list3, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeskWidgetResp)) {
            return false;
        }
        DeskWidgetResp deskWidgetResp = (DeskWidgetResp) obj;
        if (Intrinsics.c(this.latestList, deskWidgetResp.latestList) && Intrinsics.c(this.hotList, deskWidgetResp.hotList) && Intrinsics.c(this.interestList, deskWidgetResp.interestList) && Intrinsics.c(this.searchBarText, deskWidgetResp.searchBarText)) {
            return true;
        }
        return false;
    }

    public final List<Subject> getHotList() {
        return this.hotList;
    }

    public final List<Subject> getInterestList() {
        return this.interestList;
    }

    public final List<Subject> getLatestList() {
        return this.latestList;
    }

    public final String getSearchBarText() {
        return this.searchBarText;
    }

    public int hashCode() {
        int i11;
        int hashCode = ((((this.latestList.hashCode() * 31) + this.hotList.hashCode()) * 31) + this.interestList.hashCode()) * 31;
        String str = this.searchBarText;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        return hashCode + i11;
    }

    public final void setHotList(List<? extends Subject> list) {
        Intrinsics.h(list, "<set-?>");
        this.hotList = list;
    }

    public final void setInterestList(List<? extends Subject> list) {
        Intrinsics.h(list, "<set-?>");
        this.interestList = list;
    }

    public final void setLatestList(List<? extends Subject> list) {
        Intrinsics.h(list, "<set-?>");
        this.latestList = list;
    }

    public String toString() {
        List<? extends Subject> list = this.latestList;
        List<? extends Subject> list2 = this.hotList;
        List<? extends Subject> list3 = this.interestList;
        String str = this.searchBarText;
        return "DeskWidgetResp(latestList=" + list + ", hotList=" + list2 + ", interestList=" + list3 + ", searchBarText=" + str + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DeskWidgetResp(List list, List list2, List list3, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, list3, (i11 & 8) != 0 ? null : str);
    }
}
