/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.bean;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class SearchList {
    private final List groups;
    private final String moreTabId;
    private final Boolean showMore;
    private final List staffs;
    private final List subjects;
    private final String title;
    private final String topicType;
    private final List verticalRanks;

    public SearchList(String string2, String string3, Boolean bl, String string4, List list2, List list3, List list4, List list5) {
        this.topicType = string2;
        this.title = string3;
        this.showMore = bl;
        this.moreTabId = string4;
        this.subjects = list2;
        this.staffs = list3;
        this.groups = list4;
        this.verticalRanks = list5;
    }

    public static /* synthetic */ SearchList copy$default(SearchList searchList, String string2, String string3, Boolean bl, String string4, List list2, List list3, List list4, List list5, int n8, Object object) {
        SearchList searchList2 = searchList;
        int n9 = n8;
        int n10 = n8 & 1;
        String string5 = n10 != 0 ? searchList.topicType : string2;
        int n11 = n9 & 2;
        String string6 = n11 != 0 ? searchList2.title : string3;
        int n12 = n9 & 4;
        Boolean bl2 = n12 != 0 ? searchList2.showMore : bl;
        int n13 = n9 & 8;
        String string7 = n13 != 0 ? searchList2.moreTabId : string4;
        int n14 = n9 & 0x10;
        List list6 = n14 != 0 ? searchList2.subjects : list2;
        int n15 = n9 & 0x20;
        List list7 = n15 != 0 ? searchList2.staffs : list3;
        int n16 = n9 & 0x40;
        List list8 = n16 != 0 ? searchList2.groups : list4;
        List list9 = (n9 &= 0x80) != 0 ? searchList2.verticalRanks : list5;
        string2 = string5;
        string3 = string6;
        bl = bl2;
        string4 = string7;
        list2 = list6;
        list3 = list7;
        list4 = list8;
        list5 = list9;
        return searchList.copy(string5, string6, bl2, string7, list6, list7, list8, list9);
    }

    public final String component1() {
        return this.topicType;
    }

    public final String component2() {
        return this.title;
    }

    public final Boolean component3() {
        return this.showMore;
    }

    public final String component4() {
        return this.moreTabId;
    }

    public final List component5() {
        return this.subjects;
    }

    public final List component6() {
        return this.staffs;
    }

    public final List component7() {
        return this.groups;
    }

    public final List component8() {
        return this.verticalRanks;
    }

    public final SearchList copy(String string2, String string3, Boolean bl, String string4, List list2, List list3, List list4, List list5) {
        SearchList searchList = new SearchList(string2, string3, bl, string4, list2, list3, list4, list5);
        return searchList;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SearchList;
        if (!bl2) {
            return false;
        }
        object = (SearchList)object;
        Object object2 = this.topicType;
        Object object3 = ((SearchList)object).topicType;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.title;
        object3 = ((SearchList)object).title;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.showMore;
        object3 = ((SearchList)object).showMore;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.moreTabId;
        object3 = ((SearchList)object).moreTabId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.subjects;
        object3 = ((SearchList)object).subjects;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.staffs;
        object3 = ((SearchList)object).staffs;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.groups;
        object3 = ((SearchList)object).groups;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.verticalRanks;
        object = ((SearchList)object).verticalRanks;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getGroups() {
        return this.groups;
    }

    public final String getMoreTabId() {
        return this.moreTabId;
    }

    public final Boolean getShowMore() {
        return this.showMore;
    }

    public final List getStaffs() {
        return this.staffs;
    }

    public final List getSubjects() {
        return this.subjects;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTopicType() {
        return this.topicType;
    }

    public final List getVerticalRanks() {
        return this.verticalRanks;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.topicType;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.title;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.showMore;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.moreTabId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.subjects;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.staffs;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.groups;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.verticalRanks;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.topicType;
        String string3 = this.title;
        Boolean bl = this.showMore;
        String string4 = this.moreTabId;
        List list2 = this.subjects;
        List list3 = this.staffs;
        List list4 = this.groups;
        List list5 = this.verticalRanks;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SearchList(topicType=");
        stringBuilder.append(string2);
        stringBuilder.append(", title=");
        stringBuilder.append(string3);
        stringBuilder.append(", showMore=");
        stringBuilder.append(bl);
        stringBuilder.append(", moreTabId=");
        stringBuilder.append(string4);
        stringBuilder.append(", subjects=");
        stringBuilder.append(list2);
        stringBuilder.append(", staffs=");
        stringBuilder.append(list3);
        stringBuilder.append(", groups=");
        stringBuilder.append(list4);
        stringBuilder.append(", verticalRanks=");
        stringBuilder.append(list5);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

