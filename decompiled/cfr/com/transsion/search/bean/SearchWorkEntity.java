/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.bean;

import com.transsion.search.bean.AccurateSubject;
import com.transsion.search.bean.Pager;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class SearchWorkEntity
implements Serializable {
    private final AccurateSubject accurateSubject;
    private final List counts;
    private final List items;
    private final Pager pager;
    private final List staffs;
    private final Integer subjectType;
    private final List verticalRanks;

    public SearchWorkEntity(List list2, Pager pager, List list3, List list4, Integer n8, List list5, AccurateSubject accurateSubject) {
        Intrinsics.h(list2, "items");
        Intrinsics.h(pager, "pager");
        Intrinsics.h(list4, "counts");
        this.items = list2;
        this.pager = pager;
        this.verticalRanks = list3;
        this.counts = list4;
        this.subjectType = n8;
        this.staffs = list5;
        this.accurateSubject = accurateSubject;
    }

    public static /* synthetic */ SearchWorkEntity copy$default(SearchWorkEntity searchWorkEntity, List list2, Pager serializable, List list3, List object, Integer object2, List list4, AccurateSubject serializable2, int n8, Object object3) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = searchWorkEntity.items;
        }
        if ((n9 = n8 & 2) != 0) {
            serializable = searchWorkEntity.pager;
        }
        object3 = serializable;
        int n10 = n8 & 4;
        if (n10 != 0) {
            list3 = searchWorkEntity.verticalRanks;
        }
        List list5 = list3;
        n10 = n8 & 8;
        if (n10 != 0) {
            object = searchWorkEntity.counts;
        }
        List list6 = object;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            object2 = searchWorkEntity.subjectType;
        }
        Integer n11 = object2;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            list4 = searchWorkEntity.staffs;
        }
        List list7 = list4;
        n10 = n8 & 0x40;
        if (n10 != 0) {
            serializable2 = searchWorkEntity.accurateSubject;
        }
        AccurateSubject accurateSubject = serializable2;
        serializable = searchWorkEntity;
        list3 = list2;
        object = object3;
        object2 = list5;
        list4 = list6;
        serializable2 = n11;
        object3 = accurateSubject;
        return searchWorkEntity.copy(list2, (Pager)object, list5, list6, n11, list7, accurateSubject);
    }

    public final List component1() {
        return this.items;
    }

    public final Pager component2() {
        return this.pager;
    }

    public final List component3() {
        return this.verticalRanks;
    }

    public final List component4() {
        return this.counts;
    }

    public final Integer component5() {
        return this.subjectType;
    }

    public final List component6() {
        return this.staffs;
    }

    public final AccurateSubject component7() {
        return this.accurateSubject;
    }

    public final SearchWorkEntity copy(List list2, Pager pager, List list3, List list4, Integer n8, List list5, AccurateSubject accurateSubject) {
        Intrinsics.h(list2, "items");
        Intrinsics.h(pager, "pager");
        Intrinsics.h(list4, "counts");
        SearchWorkEntity searchWorkEntity = new SearchWorkEntity(list2, pager, list3, list4, n8, list5, accurateSubject);
        return searchWorkEntity;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SearchWorkEntity;
        if (!bl2) {
            return false;
        }
        object = (SearchWorkEntity)object;
        Object object2 = this.items;
        Object object3 = ((SearchWorkEntity)object).items;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.pager;
        object3 = ((SearchWorkEntity)object).pager;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.verticalRanks;
        object3 = ((SearchWorkEntity)object).verticalRanks;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.counts;
        object3 = ((SearchWorkEntity)object).counts;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.subjectType;
        object3 = ((SearchWorkEntity)object).subjectType;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.staffs;
        object3 = ((SearchWorkEntity)object).staffs;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.accurateSubject;
        object = ((SearchWorkEntity)object).accurateSubject;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final AccurateSubject getAccurateSubject() {
        return this.accurateSubject;
    }

    public final List getCounts() {
        return this.counts;
    }

    public final List getItems() {
        return this.items;
    }

    public final Pager getPager() {
        return this.pager;
    }

    public final List getStaffs() {
        return this.staffs;
    }

    public final Integer getSubjectType() {
        return this.subjectType;
    }

    public final List getVerticalRanks() {
        return this.verticalRanks;
    }

    public int hashCode() {
        List list2 = this.items;
        int n8 = ((Object)list2).hashCode() * 31;
        int n9 = this.pager.hashCode();
        n8 = (n8 + n9) * 31;
        Object object = this.verticalRanks;
        int n10 = 0;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = object.hashCode();
        }
        n8 = (n8 + n9) * 31;
        n9 = ((Object)this.counts).hashCode();
        n8 = (n8 + n9) * 31;
        object = this.subjectType;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = object.hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.staffs;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = object.hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.accurateSubject;
        if (object != null) {
            n10 = ((AccurateSubject)object).hashCode();
        }
        return n8 + n10;
    }

    public String toString() {
        List list2 = this.items;
        Pager pager = this.pager;
        List list3 = this.verticalRanks;
        List list4 = this.counts;
        Integer n8 = this.subjectType;
        List list5 = this.staffs;
        AccurateSubject accurateSubject = this.accurateSubject;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SearchWorkEntity(items=");
        stringBuilder.append(list2);
        stringBuilder.append(", pager=");
        stringBuilder.append(pager);
        stringBuilder.append(", verticalRanks=");
        stringBuilder.append(list3);
        stringBuilder.append(", counts=");
        stringBuilder.append(list4);
        stringBuilder.append(", subjectType=");
        stringBuilder.append(n8);
        stringBuilder.append(", staffs=");
        stringBuilder.append(list5);
        stringBuilder.append(", accurateSubject=");
        stringBuilder.append(accurateSubject);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

