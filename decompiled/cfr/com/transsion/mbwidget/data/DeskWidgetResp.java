/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.data;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class DeskWidgetResp
implements Serializable {
    private List hotList;
    private List interestList;
    private List latestList;
    private final String searchBarText;

    public DeskWidgetResp(List list2, List list3, List list4, String string2) {
        Intrinsics.h(list2, "latestList");
        Intrinsics.h(list3, "hotList");
        Intrinsics.h(list4, "interestList");
        this.latestList = list2;
        this.hotList = list3;
        this.interestList = list4;
        this.searchBarText = string2;
    }

    public /* synthetic */ DeskWidgetResp(List list2, List list3, List list4, String string2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 8) != 0) {
            string2 = null;
        }
        this(list2, list3, list4, string2);
    }

    public static /* synthetic */ DeskWidgetResp copy$default(DeskWidgetResp deskWidgetResp, List list2, List list3, List list4, String string2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = deskWidgetResp.latestList;
        }
        if ((n9 = n8 & 2) != 0) {
            list3 = deskWidgetResp.hotList;
        }
        if ((n9 = n8 & 4) != 0) {
            list4 = deskWidgetResp.interestList;
        }
        if ((n8 &= 8) != 0) {
            string2 = deskWidgetResp.searchBarText;
        }
        return deskWidgetResp.copy(list2, list3, list4, string2);
    }

    public final List component1() {
        return this.latestList;
    }

    public final List component2() {
        return this.hotList;
    }

    public final List component3() {
        return this.interestList;
    }

    public final String component4() {
        return this.searchBarText;
    }

    public final DeskWidgetResp copy(List list2, List list3, List list4, String string2) {
        Intrinsics.h(list2, "latestList");
        Intrinsics.h(list3, "hotList");
        Intrinsics.h(list4, "interestList");
        DeskWidgetResp deskWidgetResp = new DeskWidgetResp(list2, list3, list4, string2);
        return deskWidgetResp;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof DeskWidgetResp;
        if (!bl2) {
            return false;
        }
        object = (DeskWidgetResp)object;
        Object object2 = this.latestList;
        List list2 = ((DeskWidgetResp)object).latestList;
        bl2 = Intrinsics.c(object2, list2);
        if (!bl2) {
            return false;
        }
        object2 = this.hotList;
        list2 = ((DeskWidgetResp)object).hotList;
        bl2 = Intrinsics.c(object2, list2);
        if (!bl2) {
            return false;
        }
        object2 = this.interestList;
        list2 = ((DeskWidgetResp)object).interestList;
        bl2 = Intrinsics.c(object2, list2);
        if (!bl2) {
            return false;
        }
        object2 = this.searchBarText;
        object = ((DeskWidgetResp)object).searchBarText;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getHotList() {
        return this.hotList;
    }

    public final List getInterestList() {
        return this.interestList;
    }

    public final List getLatestList() {
        return this.latestList;
    }

    public final String getSearchBarText() {
        return this.searchBarText;
    }

    public int hashCode() {
        List list2 = this.latestList;
        int n8 = ((Object)list2).hashCode() * 31;
        int n9 = ((Object)this.hotList).hashCode();
        n8 = (n8 + n9) * 31;
        n9 = ((Object)this.interestList).hashCode();
        n8 = (n8 + n9) * 31;
        String string2 = this.searchBarText;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        return n8 + n9;
    }

    public final void setHotList(List list2) {
        Intrinsics.h(list2, "<set-?>");
        this.hotList = list2;
    }

    public final void setInterestList(List list2) {
        Intrinsics.h(list2, "<set-?>");
        this.interestList = list2;
    }

    public final void setLatestList(List list2) {
        Intrinsics.h(list2, "<set-?>");
        this.latestList = list2;
    }

    public String toString() {
        List list2 = this.latestList;
        List list3 = this.hotList;
        List list4 = this.interestList;
        String string2 = this.searchBarText;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DeskWidgetResp(latestList=");
        stringBuilder.append(list2);
        stringBuilder.append(", hotList=");
        stringBuilder.append(list3);
        stringBuilder.append(", interestList=");
        stringBuilder.append(list4);
        stringBuilder.append(", searchBarText=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

