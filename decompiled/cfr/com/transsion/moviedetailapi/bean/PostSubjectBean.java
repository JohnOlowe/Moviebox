/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.Subject;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class PostSubjectBean
implements Serializable {
    private Group group;
    private transient boolean isRefresh;
    private List items;
    private Pager pager;
    private Subject subject;

    public PostSubjectBean(List list2, Pager pager, Subject subject, Group group) {
        this.items = list2;
        this.pager = pager;
        this.subject = subject;
        this.group = group;
    }

    public static /* synthetic */ PostSubjectBean copy$default(PostSubjectBean postSubjectBean, List list2, Pager pager, Subject subject, Group group, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = postSubjectBean.items;
        }
        if ((n9 = n8 & 2) != 0) {
            pager = postSubjectBean.pager;
        }
        if ((n9 = n8 & 4) != 0) {
            subject = postSubjectBean.subject;
        }
        if ((n8 &= 8) != 0) {
            group = postSubjectBean.group;
        }
        return postSubjectBean.copy(list2, pager, subject, group);
    }

    public final List component1() {
        return this.items;
    }

    public final Pager component2() {
        return this.pager;
    }

    public final Subject component3() {
        return this.subject;
    }

    public final Group component4() {
        return this.group;
    }

    public final PostSubjectBean copy(List list2, Pager pager, Subject subject, Group group) {
        PostSubjectBean postSubjectBean = new PostSubjectBean(list2, pager, subject, group);
        return postSubjectBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof PostSubjectBean;
        if (!bl2) {
            return false;
        }
        object = (PostSubjectBean)object;
        Object object2 = this.items;
        Object object3 = ((PostSubjectBean)object).items;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.pager;
        object3 = ((PostSubjectBean)object).pager;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.subject;
        object3 = ((PostSubjectBean)object).subject;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.group;
        object = ((PostSubjectBean)object).group;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Group getGroup() {
        return this.group;
    }

    public final List getItems() {
        return this.items;
    }

    public final Pager getPager() {
        return this.pager;
    }

    public final Subject getSubject() {
        return this.subject;
    }

    public int hashCode() {
        int n8;
        int n9;
        List list2 = this.items;
        int n10 = 0;
        if (list2 == null) {
            n9 = 0;
            list2 = null;
        } else {
            n9 = ((Object)list2).hashCode();
        }
        n9 *= 31;
        Serializable serializable = this.pager;
        if (serializable == null) {
            n8 = 0;
            serializable = null;
        } else {
            n8 = ((Pager)serializable).hashCode();
        }
        n9 = (n9 + n8) * 31;
        serializable = this.subject;
        if (serializable == null) {
            n8 = 0;
            serializable = null;
        } else {
            n8 = serializable.hashCode();
        }
        n9 = (n9 + n8) * 31;
        serializable = this.group;
        if (serializable != null) {
            n10 = ((Group)serializable).hashCode();
        }
        return n9 + n10;
    }

    public final boolean isRefresh() {
        return this.isRefresh;
    }

    public final void setGroup(Group group) {
        this.group = group;
    }

    public final void setItems(List list2) {
        this.items = list2;
    }

    public final void setPager(Pager pager) {
        this.pager = pager;
    }

    public final void setRefresh(boolean bl) {
        this.isRefresh = bl;
    }

    public final void setSubject(Subject subject) {
        this.subject = subject;
    }

    public String toString() {
        List list2 = this.items;
        Pager pager = this.pager;
        Subject subject = this.subject;
        Group group = this.group;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PostSubjectBean(items=");
        stringBuilder.append(list2);
        stringBuilder.append(", pager=");
        stringBuilder.append(pager);
        stringBuilder.append(", subject=");
        stringBuilder.append(subject);
        stringBuilder.append(", group=");
        stringBuilder.append(group);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

