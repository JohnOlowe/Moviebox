/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.bean;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class SubtitleListBean
implements Serializable {
    private List extSubtitle;
    private String subjectId;

    public SubtitleListBean(String string2, List list2) {
        this.subjectId = string2;
        this.extSubtitle = list2;
    }

    public static /* synthetic */ SubtitleListBean copy$default(SubtitleListBean subtitleListBean, String string2, List list2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = subtitleListBean.subjectId;
        }
        if ((n8 &= 2) != 0) {
            list2 = subtitleListBean.extSubtitle;
        }
        return subtitleListBean.copy(string2, list2);
    }

    public final String component1() {
        return this.subjectId;
    }

    public final List component2() {
        return this.extSubtitle;
    }

    public final SubtitleListBean copy(String string2, List list2) {
        SubtitleListBean subtitleListBean = new SubtitleListBean(string2, list2);
        return subtitleListBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SubtitleListBean;
        if (!bl2) {
            return false;
        }
        object = (SubtitleListBean)object;
        Object object2 = this.subjectId;
        String string2 = ((SubtitleListBean)object).subjectId;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.extSubtitle;
        object = ((SubtitleListBean)object).extSubtitle;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getExtSubtitle() {
        return this.extSubtitle;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public int hashCode() {
        int n8;
        String string2 = this.subjectId;
        int n9 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n8 *= 31;
        List list2 = this.extSubtitle;
        if (list2 != null) {
            n9 = ((Object)list2).hashCode();
        }
        return n8 + n9;
    }

    public final void setExtSubtitle(List list2) {
        this.extSubtitle = list2;
    }

    public final void setSubjectId(String string2) {
        this.subjectId = string2;
    }

    public String toString() {
        String string2 = this.subjectId;
        List list2 = this.extSubtitle;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SubtitleListBean(subjectId=");
        stringBuilder.append(string2);
        stringBuilder.append(", extSubtitle=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

