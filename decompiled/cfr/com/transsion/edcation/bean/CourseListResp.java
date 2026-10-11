/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation.bean;

import com.transsion.moviedetailapi.bean.Pager;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class CourseListResp
implements Serializable {
    private List items;
    private final Pager pager;

    public CourseListResp(List list2, Pager pager) {
        Intrinsics.h(list2, "items");
        this.items = list2;
        this.pager = pager;
    }

    public static /* synthetic */ CourseListResp copy$default(CourseListResp courseListResp, List list2, Pager pager, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = courseListResp.items;
        }
        if ((n8 &= 2) != 0) {
            pager = courseListResp.pager;
        }
        return courseListResp.copy(list2, pager);
    }

    public final List component1() {
        return this.items;
    }

    public final Pager component2() {
        return this.pager;
    }

    public final CourseListResp copy(List list2, Pager pager) {
        Intrinsics.h(list2, "items");
        CourseListResp courseListResp = new CourseListResp(list2, pager);
        return courseListResp;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof CourseListResp;
        if (!bl2) {
            return false;
        }
        object = (CourseListResp)object;
        Object object2 = this.items;
        List list2 = ((CourseListResp)object).items;
        bl2 = Intrinsics.c(object2, list2);
        if (!bl2) {
            return false;
        }
        object2 = this.pager;
        object = ((CourseListResp)object).pager;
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
        int n9 = ((Object)list2).hashCode() * 31;
        Pager pager = this.pager;
        if (pager == null) {
            n8 = 0;
            pager = null;
        } else {
            n8 = pager.hashCode();
        }
        return n9 + n8;
    }

    public final void setItems(List list2) {
        Intrinsics.h(list2, "<set-?>");
        this.items = list2;
    }

    public String toString() {
        List list2 = this.items;
        Pager pager = this.pager;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CourseListResp(items=");
        stringBuilder.append(list2);
        stringBuilder.append(", pager=");
        stringBuilder.append(pager);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

