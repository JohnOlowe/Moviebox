/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class SubjectDl
implements Serializable {
    private List extSubtitle;
    private String postId;
    private String resourceId;
    private Long size;
    private String sourceUrl;
    private String url;

    public SubjectDl(String string2, String string3, Long l8, String string4, String string5, List list2) {
        this.resourceId = string2;
        this.url = string3;
        this.size = l8;
        this.sourceUrl = string4;
        this.postId = string5;
        this.extSubtitle = list2;
    }

    public static /* synthetic */ SubjectDl copy$default(SubjectDl subjectDl, String string2, String object, Long object2, String object3, String object4, List object5, int n8, Object object6) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = subjectDl.resourceId;
        }
        if ((n9 = n8 & 2) != 0) {
            object = subjectDl.url;
        }
        object6 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            object2 = subjectDl.size;
        }
        Long l8 = object2;
        n10 = n8 & 8;
        if (n10 != 0) {
            object3 = subjectDl.sourceUrl;
        }
        String string3 = object3;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            object4 = subjectDl.postId;
        }
        String string4 = object4;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            object5 = subjectDl.extSubtitle;
        }
        List list2 = object5;
        object = subjectDl;
        object2 = string2;
        object3 = object6;
        object4 = l8;
        object5 = string3;
        object6 = list2;
        return subjectDl.copy(string2, (String)object3, l8, string3, string4, list2);
    }

    public final String component1() {
        return this.resourceId;
    }

    public final String component2() {
        return this.url;
    }

    public final Long component3() {
        return this.size;
    }

    public final String component4() {
        return this.sourceUrl;
    }

    public final String component5() {
        return this.postId;
    }

    public final List component6() {
        return this.extSubtitle;
    }

    public final SubjectDl copy(String string2, String string3, Long l8, String string4, String string5, List list2) {
        SubjectDl subjectDl = new SubjectDl(string2, string3, l8, string4, string5, list2);
        return subjectDl;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SubjectDl;
        if (!bl2) {
            return false;
        }
        object = (SubjectDl)object;
        Object object2 = this.resourceId;
        Object object3 = ((SubjectDl)object).resourceId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.url;
        object3 = ((SubjectDl)object).url;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.size;
        object3 = ((SubjectDl)object).size;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.sourceUrl;
        object3 = ((SubjectDl)object).sourceUrl;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.postId;
        object3 = ((SubjectDl)object).postId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.extSubtitle;
        object = ((SubjectDl)object).extSubtitle;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getExtSubtitle() {
        return this.extSubtitle;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final Long getSize() {
        return this.size;
    }

    public final String getSourceUrl() {
        return this.sourceUrl;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.resourceId;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.url;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.size;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.sourceUrl;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.postId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.extSubtitle;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public final void setExtSubtitle(List list2) {
        this.extSubtitle = list2;
    }

    public final void setPostId(String string2) {
        this.postId = string2;
    }

    public final void setResourceId(String string2) {
        this.resourceId = string2;
    }

    public final void setSize(Long l8) {
        this.size = l8;
    }

    public final void setSourceUrl(String string2) {
        this.sourceUrl = string2;
    }

    public final void setUrl(String string2) {
        this.url = string2;
    }

    public String toString() {
        String string2 = this.resourceId;
        String string3 = this.url;
        Long l8 = this.size;
        String string4 = this.sourceUrl;
        String string5 = this.postId;
        List list2 = this.extSubtitle;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SubjectDl(resourceId=");
        stringBuilder.append(string2);
        stringBuilder.append(", url=");
        stringBuilder.append(string3);
        stringBuilder.append(", size=");
        stringBuilder.append(l8);
        stringBuilder.append(", sourceUrl=");
        stringBuilder.append(string4);
        stringBuilder.append(", postId=");
        stringBuilder.append(string5);
        stringBuilder.append(", extSubtitle=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

