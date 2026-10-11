/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.staff.bean;

import com.transsion.postdetail.bean.Pager;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class MovieStaffSubjectList
implements Serializable {
    private List items;
    private Pager pager;

    public MovieStaffSubjectList(List list2, Pager pager) {
        this.items = list2;
        this.pager = pager;
    }

    public static /* synthetic */ MovieStaffSubjectList copy$default(MovieStaffSubjectList movieStaffSubjectList, List list2, Pager pager, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = movieStaffSubjectList.items;
        }
        if ((n8 &= 2) != 0) {
            pager = movieStaffSubjectList.pager;
        }
        return movieStaffSubjectList.copy(list2, pager);
    }

    public final List component1() {
        return this.items;
    }

    public final Pager component2() {
        return this.pager;
    }

    public final MovieStaffSubjectList copy(List list2, Pager pager) {
        MovieStaffSubjectList movieStaffSubjectList = new MovieStaffSubjectList(list2, pager);
        return movieStaffSubjectList;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MovieStaffSubjectList;
        if (!bl2) {
            return false;
        }
        object = (MovieStaffSubjectList)object;
        Object object2 = this.items;
        List list2 = ((MovieStaffSubjectList)object).items;
        bl2 = Intrinsics.c(object2, list2);
        if (!bl2) {
            return false;
        }
        object2 = this.pager;
        object = ((MovieStaffSubjectList)object).pager;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getItems() {
        return this.items;
    }

    public final Pager getPager() {
        return this.pager;
    }

    public int hashCode() {
        int n8;
        List list2 = this.items;
        int n9 = 0;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        n8 *= 31;
        Pager pager = this.pager;
        if (pager != null) {
            n9 = pager.hashCode();
        }
        return n8 + n9;
    }

    public final void setItems(List list2) {
        this.items = list2;
    }

    public final void setPager(Pager pager) {
        this.pager = pager;
    }

    public String toString() {
        List list2 = this.items;
        Pager pager = this.pager;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MovieStaffSubjectList(items=");
        stringBuilder.append(list2);
        stringBuilder.append(", pager=");
        stringBuilder.append(pager);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

