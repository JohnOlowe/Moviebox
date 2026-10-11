package com.transsion.search.bean;

import androidx.annotation.Keep;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.Subject;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Bo\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\t¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\tHÆ\u0003J\u0011\u0010%\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\tHÆ\u0003J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\tHÆ\u0003J\u0001\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010(J\u0013\u0010)\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001b¨\u0006."}, d2 = {"Lcom/transsion/search/bean/SearchList;", "", "topicType", "", "title", "showMore", "", "moreTabId", "subjects", "", "Lcom/transsion/moviedetailapi/bean/Subject;", "staffs", "Lcom/transsion/moviedetailapi/bean/Staff;", "groups", "Lcom/transsion/moviedetailapi/bean/Group;", "verticalRanks", "Lcom/transsion/search/bean/VerticalRank;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getTopicType", "()Ljava/lang/String;", "getTitle", "getShowMore", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getMoreTabId", "getSubjects", "()Ljava/util/List;", "getStaffs", "getGroups", "getVerticalRanks", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lcom/transsion/search/bean/SearchList;", "equals", "other", "hashCode", "", "toString", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class SearchList {
    private final List<Group> groups;
    private final String moreTabId;
    private final Boolean showMore;
    private final List<Staff> staffs;
    private final List<Subject> subjects;
    private final String title;
    private final String topicType;
    private final List<VerticalRank> verticalRanks;

    public SearchList(String str, String str2, Boolean bool, String str3, List<? extends Subject> list, List<? extends Staff> list2, List<Group> list3, List<VerticalRank> list4) {
        this.topicType = str;
        this.title = str2;
        this.showMore = bool;
        this.moreTabId = str3;
        this.subjects = list;
        this.staffs = list2;
        this.groups = list3;
        this.verticalRanks = list4;
    }

    public static /* synthetic */ SearchList copy$default(SearchList searchList, String str, String str2, Boolean bool, String str3, List list, List list2, List list3, List list4, int i11, Object obj) {
        String str4;
        String str5;
        Boolean bool2;
        String str6;
        List list5;
        List list6;
        List list7;
        List list8;
        SearchList searchList2 = searchList;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str4 = searchList2.topicType;
        } else {
            str4 = str;
        }
        if ((i12 & 2) != 0) {
            str5 = searchList2.title;
        } else {
            str5 = str2;
        }
        if ((i12 & 4) != 0) {
            bool2 = searchList2.showMore;
        } else {
            bool2 = bool;
        }
        if ((i12 & 8) != 0) {
            str6 = searchList2.moreTabId;
        } else {
            str6 = str3;
        }
        if ((i12 & 16) != 0) {
            list5 = searchList2.subjects;
        } else {
            list5 = list;
        }
        if ((i12 & 32) != 0) {
            list6 = searchList2.staffs;
        } else {
            list6 = list2;
        }
        if ((i12 & 64) != 0) {
            list7 = searchList2.groups;
        } else {
            list7 = list3;
        }
        if ((i12 & 128) != 0) {
            list8 = searchList2.verticalRanks;
        } else {
            list8 = list4;
        }
        return searchList.copy(str4, str5, bool2, str6, list5, list6, list7, list8);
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

    public final List<Subject> component5() {
        return this.subjects;
    }

    public final List<Staff> component6() {
        return this.staffs;
    }

    public final List<Group> component7() {
        return this.groups;
    }

    public final List<VerticalRank> component8() {
        return this.verticalRanks;
    }

    public final SearchList copy(String str, String str2, Boolean bool, String str3, List<? extends Subject> list, List<? extends Staff> list2, List<Group> list3, List<VerticalRank> list4) {
        return new SearchList(str, str2, bool, str3, list, list2, list3, list4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchList)) {
            return false;
        }
        SearchList searchList = (SearchList) obj;
        if (Intrinsics.c(this.topicType, searchList.topicType) && Intrinsics.c(this.title, searchList.title) && Intrinsics.c(this.showMore, searchList.showMore) && Intrinsics.c(this.moreTabId, searchList.moreTabId) && Intrinsics.c(this.subjects, searchList.subjects) && Intrinsics.c(this.staffs, searchList.staffs) && Intrinsics.c(this.groups, searchList.groups) && Intrinsics.c(this.verticalRanks, searchList.verticalRanks)) {
            return true;
        }
        return false;
    }

    public final List<Group> getGroups() {
        return this.groups;
    }

    public final String getMoreTabId() {
        return this.moreTabId;
    }

    public final Boolean getShowMore() {
        return this.showMore;
    }

    public final List<Staff> getStaffs() {
        return this.staffs;
    }

    public final List<Subject> getSubjects() {
        return this.subjects;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTopicType() {
        return this.topicType;
    }

    public final List<VerticalRank> getVerticalRanks() {
        return this.verticalRanks;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        String str = this.topicType;
        int i18 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i19 = i11 * 31;
        String str2 = this.title;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i20 = (i19 + i12) * 31;
        Boolean bool = this.showMore;
        if (bool == null) {
            i13 = 0;
        } else {
            i13 = bool.hashCode();
        }
        int i21 = (i20 + i13) * 31;
        String str3 = this.moreTabId;
        if (str3 == null) {
            i14 = 0;
        } else {
            i14 = str3.hashCode();
        }
        int i22 = (i21 + i14) * 31;
        List<Subject> list = this.subjects;
        if (list == null) {
            i15 = 0;
        } else {
            i15 = list.hashCode();
        }
        int i23 = (i22 + i15) * 31;
        List<Staff> list2 = this.staffs;
        if (list2 == null) {
            i16 = 0;
        } else {
            i16 = list2.hashCode();
        }
        int i24 = (i23 + i16) * 31;
        List<Group> list3 = this.groups;
        if (list3 == null) {
            i17 = 0;
        } else {
            i17 = list3.hashCode();
        }
        int i25 = (i24 + i17) * 31;
        List<VerticalRank> list4 = this.verticalRanks;
        if (list4 != null) {
            i18 = list4.hashCode();
        }
        return i25 + i18;
    }

    public String toString() {
        String str = this.topicType;
        String str2 = this.title;
        Boolean bool = this.showMore;
        String str3 = this.moreTabId;
        List<Subject> list = this.subjects;
        List<Staff> list2 = this.staffs;
        List<Group> list3 = this.groups;
        List<VerticalRank> list4 = this.verticalRanks;
        return "SearchList(topicType=" + str + ", title=" + str2 + ", showMore=" + bool + ", moreTabId=" + str3 + ", subjects=" + list + ", staffs=" + list2 + ", groups=" + list3 + ", verticalRanks=" + list4 + ")";
    }
}
