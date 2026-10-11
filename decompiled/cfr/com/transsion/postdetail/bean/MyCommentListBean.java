/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.bean;

import com.transsion.postdetail.bean.Pager;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class MyCommentListBean
implements Serializable {
    private List commentList;
    private Pager pager;

    public MyCommentListBean(List list2, Pager pager) {
        this.commentList = list2;
        this.pager = pager;
    }

    public static /* synthetic */ MyCommentListBean copy$default(MyCommentListBean myCommentListBean, List list2, Pager pager, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = myCommentListBean.commentList;
        }
        if ((n8 &= 2) != 0) {
            pager = myCommentListBean.pager;
        }
        return myCommentListBean.copy(list2, pager);
    }

    public final List component1() {
        return this.commentList;
    }

    public final Pager component2() {
        return this.pager;
    }

    public final MyCommentListBean copy(List list2, Pager pager) {
        MyCommentListBean myCommentListBean = new MyCommentListBean(list2, pager);
        return myCommentListBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MyCommentListBean;
        if (!bl2) {
            return false;
        }
        object = (MyCommentListBean)object;
        Object object2 = this.commentList;
        List list2 = ((MyCommentListBean)object).commentList;
        bl2 = Intrinsics.c(object2, list2);
        if (!bl2) {
            return false;
        }
        object2 = this.pager;
        object = ((MyCommentListBean)object).pager;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getCommentList() {
        return this.commentList;
    }

    public final Pager getPager() {
        return this.pager;
    }

    public int hashCode() {
        int n8;
        List list2 = this.commentList;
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

    public final void setCommentList(List list2) {
        this.commentList = list2;
    }

    public final void setPager(Pager pager) {
        this.pager = pager;
    }

    public String toString() {
        List list2 = this.commentList;
        Pager pager = this.pager;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MyCommentListBean(commentList=");
        stringBuilder.append(list2);
        stringBuilder.append(", pager=");
        stringBuilder.append(pager);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

