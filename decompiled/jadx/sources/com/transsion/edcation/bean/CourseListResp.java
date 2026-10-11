package com.transsion.edcation.bean;

import com.transsion.moviedetailapi.bean.Pager;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/transsion/edcation/bean/CourseListResp;", "Ljava/io/Serializable;", "items", "", "Lcom/transsion/edcation/bean/CourseBean;", "pager", "Lcom/transsion/moviedetailapi/bean/Pager;", "<init>", "(Ljava/util/List;Lcom/transsion/moviedetailapi/bean/Pager;)V", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "getPager", "()Lcom/transsion/moviedetailapi/bean/Pager;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Education_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class CourseListResp implements Serializable {
    private List<CourseBean> items;
    private final Pager pager;

    public CourseListResp(List<CourseBean> list, Pager pager2) {
        Intrinsics.h(list, "items");
        this.items = list;
        this.pager = pager2;
    }

    public static /* synthetic */ CourseListResp copy$default(CourseListResp courseListResp, List<CourseBean> list, Pager pager2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = courseListResp.items;
        }
        if ((i11 & 2) != 0) {
            pager2 = courseListResp.pager;
        }
        return courseListResp.copy(list, pager2);
    }

    public final List<CourseBean> component1() {
        return this.items;
    }

    public final Pager component2() {
        return this.pager;
    }

    public final CourseListResp copy(List<CourseBean> list, Pager pager2) {
        Intrinsics.h(list, "items");
        return new CourseListResp(list, pager2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CourseListResp)) {
            return false;
        }
        CourseListResp courseListResp = (CourseListResp) obj;
        if (Intrinsics.c(this.items, courseListResp.items) && Intrinsics.c(this.pager, courseListResp.pager)) {
            return true;
        }
        return false;
    }

    public final List<CourseBean> getItems() {
        return this.items;
    }

    public final Pager getPager() {
        return this.pager;
    }

    public int hashCode() {
        int i11;
        int hashCode = this.items.hashCode() * 31;
        Pager pager2 = this.pager;
        if (pager2 == null) {
            i11 = 0;
        } else {
            i11 = pager2.hashCode();
        }
        return hashCode + i11;
    }

    public final void setItems(List<CourseBean> list) {
        Intrinsics.h(list, "<set-?>");
        this.items = list;
    }

    public String toString() {
        List<CourseBean> list = this.items;
        Pager pager2 = this.pager;
        return "CourseListResp(items=" + list + ", pager=" + pager2 + ")";
    }
}
