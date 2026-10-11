/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.bean;

import com.transsion.postdetail.bean.Pager;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class CommentListBean
implements Serializable {
    private List commentList;
    private Pager pager;

    public CommentListBean(List list2, Pager pager) {
        this.commentList = list2;
        this.pager = pager;
    }

    public static /* synthetic */ CommentListBean copy$default(CommentListBean commentListBean, List list2, Pager pager, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = commentListBean.commentList;
        }
        if ((n8 &= 2) != 0) {
            pager = commentListBean.pager;
        }
        return commentListBean.copy(list2, pager);
    }

    public final List component1() {
        return this.commentList;
    }

    public final Pager component2() {
        return this.pager;
    }

    public final CommentListBean copy(List list2, Pager pager) {
        CommentListBean commentListBean = new CommentListBean(list2, pager);
        return commentListBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof CommentListBean;
        if (!bl2) {
            return false;
        }
        object = (CommentListBean)object;
        Object object2 = this.commentList;
        List list2 = ((CommentListBean)object).commentList;
        bl2 = Intrinsics.c(object2, list2);
        if (!bl2) {
            return false;
        }
        object2 = this.pager;
        object = ((CommentListBean)object).pager;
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
        stringBuilder.append("CommentListBean(commentList=");
        stringBuilder.append(list2);
        stringBuilder.append(", pager=");
        stringBuilder.append(pager);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

