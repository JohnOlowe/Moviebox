/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ResourceDetectors
implements Serializable {
    private String downloadUrl;
    private List extSubtitle;
    private Long firstSize;
    private String postId;
    private transient Integer resolution;
    private List resolutionList;
    private String resourceId;
    private String resourceLink;
    private String source;
    private Integer totalEpisode;
    private Long totalSize;
    private Integer type;
    private String uploadBy;
    private String uploadTime;

    public ResourceDetectors() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    public ResourceDetectors(Integer n8, Integer n9, Long l8, String string2, String string3, String string4, String string5, String string6, String string7, Long l9, String string8, List list2, List list3, Integer n10) {
        this.type = n8;
        this.totalEpisode = n9;
        this.totalSize = l8;
        this.uploadTime = string2;
        this.uploadBy = string3;
        this.resourceLink = string4;
        this.downloadUrl = string5;
        this.source = string6;
        this.resourceId = string7;
        this.firstSize = l9;
        this.postId = string8;
        this.extSubtitle = list2;
        this.resolutionList = list3;
        this.resolution = n10;
    }

    public /* synthetic */ ResourceDetectors(Integer serializable, Integer n8, Long number, String object, String string2, String string3, String string4, String string5, String string6, Long object2, String object3, List object4, List list2, Integer object5, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        List list3;
        String string7;
        Long l8;
        String string8;
        String string9;
        String string10;
        String string11;
        String string12;
        String string13;
        Long l9;
        Integer n10;
        int n11 = n9;
        int n12 = n9 & 1;
        Integer n13 = 0;
        Integer n14 = n12 != 0 ? n13 : serializable;
        int n15 = n11 & 2;
        List list4 = null;
        if (n15 != 0) {
            n15 = 0;
            n10 = null;
        } else {
            n10 = n8;
        }
        int n16 = n11 & 4;
        if (n16 != 0) {
            n16 = 0;
            l9 = null;
        } else {
            l9 = number;
        }
        int n17 = n11 & 8;
        if (n17 != 0) {
            n17 = 0;
            string13 = null;
        } else {
            string13 = object;
        }
        int n18 = n11 & 0x10;
        if (n18 != 0) {
            n18 = 0;
            string12 = null;
        } else {
            string12 = string2;
        }
        int n19 = n11 & 0x20;
        if (n19 != 0) {
            n19 = 0;
            string11 = null;
        } else {
            string11 = string3;
        }
        int n20 = n11 & 0x40;
        if (n20 != 0) {
            n20 = 0;
            string10 = null;
        } else {
            string10 = string4;
        }
        int n21 = n11 & 0x80;
        if (n21 != 0) {
            n21 = 0;
            string9 = null;
        } else {
            string9 = string5;
        }
        int n22 = n11 & 0x100;
        if (n22 != 0) {
            n22 = 0;
            string8 = null;
        } else {
            string8 = string6;
        }
        int n23 = n11 & 0x200;
        if (n23 != 0) {
            n23 = 0;
            l8 = null;
        } else {
            l8 = object2;
        }
        int n24 = n11 & 0x400;
        if (n24 != 0) {
            n24 = 0;
            string7 = null;
        } else {
            string7 = object3;
        }
        int n25 = n11 & 0x800;
        if (n25 != 0) {
            n25 = 0;
            list3 = null;
        } else {
            list3 = object4;
        }
        int n26 = n11 & 0x1000;
        if (n26 == 0) {
            list4 = list2;
        }
        if ((n11 &= 0x2000) == 0) {
            n13 = object5;
        }
        serializable = this;
        n8 = n14;
        number = n10;
        object = l9;
        string2 = string13;
        string3 = string12;
        string4 = string11;
        string5 = string10;
        string6 = string9;
        object2 = string8;
        object3 = l8;
        object4 = string7;
        list2 = list3;
        object5 = list4;
        this(n14, n10, l9, string13, string12, string11, string10, string9, string8, l8, string7, list3, list4, n13);
    }

    public static /* synthetic */ ResourceDetectors copy$default(ResourceDetectors resourceDetectors, Integer n8, Integer n9, Long l8, String string2, String string3, String string4, String string5, String string6, String string7, Long l9, String string8, List list2, List list3, Integer n10, int n11, Object object) {
        ResourceDetectors resourceDetectors2 = resourceDetectors;
        int n12 = n11;
        int n13 = n11 & 1;
        Integer n14 = n13 != 0 ? resourceDetectors.type : n8;
        int n15 = n12 & 2;
        Integer n16 = n15 != 0 ? resourceDetectors2.totalEpisode : n9;
        int n17 = n12 & 4;
        Long l10 = n17 != 0 ? resourceDetectors2.totalSize : l8;
        int n18 = n12 & 8;
        String string9 = n18 != 0 ? resourceDetectors2.uploadTime : string2;
        int n19 = n12 & 0x10;
        String string10 = n19 != 0 ? resourceDetectors2.uploadBy : string3;
        int n20 = n12 & 0x20;
        String string11 = n20 != 0 ? resourceDetectors2.resourceLink : string4;
        int n21 = n12 & 0x40;
        String string12 = n21 != 0 ? resourceDetectors2.downloadUrl : string5;
        int n22 = n12 & 0x80;
        String string13 = n22 != 0 ? resourceDetectors2.source : string6;
        int n23 = n12 & 0x100;
        String string14 = n23 != 0 ? resourceDetectors2.resourceId : string7;
        int n24 = n12 & 0x200;
        Long l11 = n24 != 0 ? resourceDetectors2.firstSize : l9;
        int n25 = n12 & 0x400;
        String string15 = n25 != 0 ? resourceDetectors2.postId : string8;
        int n26 = n12 & 0x800;
        List list4 = n26 != 0 ? resourceDetectors2.extSubtitle : list2;
        int n27 = n12 & 0x1000;
        List list5 = n27 != 0 ? resourceDetectors2.resolutionList : list3;
        Integer n28 = (n12 &= 0x2000) != 0 ? resourceDetectors2.resolution : n10;
        n8 = n14;
        n9 = n16;
        l8 = l10;
        string2 = string9;
        string3 = string10;
        string4 = string11;
        string5 = string12;
        string6 = string13;
        string7 = string14;
        l9 = l11;
        string8 = string15;
        list2 = list4;
        list3 = list5;
        n10 = n28;
        return resourceDetectors.copy(n14, n16, l10, string9, string10, string11, string12, string13, string14, l11, string15, list4, list5, n28);
    }

    public final Integer component1() {
        return this.type;
    }

    public final Long component10() {
        return this.firstSize;
    }

    public final String component11() {
        return this.postId;
    }

    public final List component12() {
        return this.extSubtitle;
    }

    public final List component13() {
        return this.resolutionList;
    }

    public final Integer component14() {
        return this.resolution;
    }

    public final Integer component2() {
        return this.totalEpisode;
    }

    public final Long component3() {
        return this.totalSize;
    }

    public final String component4() {
        return this.uploadTime;
    }

    public final String component5() {
        return this.uploadBy;
    }

    public final String component6() {
        return this.resourceLink;
    }

    public final String component7() {
        return this.downloadUrl;
    }

    public final String component8() {
        return this.source;
    }

    public final String component9() {
        return this.resourceId;
    }

    public final ResourceDetectors copy(Integer n8, Integer n9, Long l8, String string2, String string3, String string4, String string5, String string6, String string7, Long l9, String string8, List list2, List list3, Integer n10) {
        ResourceDetectors resourceDetectors = new ResourceDetectors(n8, n9, l8, string2, string3, string4, string5, string6, string7, l9, string8, list2, list3, n10);
        return resourceDetectors;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ResourceDetectors;
        if (!bl2) {
            return false;
        }
        object = (ResourceDetectors)object;
        Object object2 = this.type;
        Object object3 = ((ResourceDetectors)object).type;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.totalEpisode;
        object3 = ((ResourceDetectors)object).totalEpisode;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.totalSize;
        object3 = ((ResourceDetectors)object).totalSize;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.uploadTime;
        object3 = ((ResourceDetectors)object).uploadTime;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.uploadBy;
        object3 = ((ResourceDetectors)object).uploadBy;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.resourceLink;
        object3 = ((ResourceDetectors)object).resourceLink;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.downloadUrl;
        object3 = ((ResourceDetectors)object).downloadUrl;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.source;
        object3 = ((ResourceDetectors)object).source;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.resourceId;
        object3 = ((ResourceDetectors)object).resourceId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.firstSize;
        object3 = ((ResourceDetectors)object).firstSize;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.postId;
        object3 = ((ResourceDetectors)object).postId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.extSubtitle;
        object3 = ((ResourceDetectors)object).extSubtitle;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.resolutionList;
        object3 = ((ResourceDetectors)object).resolutionList;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.resolution;
        object = ((ResourceDetectors)object).resolution;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    public final List getExtSubtitle() {
        return this.extSubtitle;
    }

    public final Long getFirstSize() {
        return this.firstSize;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final Integer getResolution() {
        return this.resolution;
    }

    public final List getResolutionList() {
        return this.resolutionList;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final String getResourceLink() {
        return this.resourceLink;
    }

    public final String getSource() {
        return this.source;
    }

    public final Integer getTotalEpisode() {
        return this.totalEpisode;
    }

    public final Long getTotalSize() {
        return this.totalSize;
    }

    public final Integer getType() {
        return this.type;
    }

    public final String getUploadBy() {
        return this.uploadBy;
    }

    public final String getUploadTime() {
        return this.uploadTime;
    }

    public int hashCode() {
        int n8;
        int n9;
        Integer n10 = this.type;
        int n11 = 0;
        if (n10 == null) {
            n9 = 0;
            n10 = null;
        } else {
            n9 = ((Object)n10).hashCode();
        }
        n9 *= 31;
        Object object = this.totalEpisode;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.totalSize;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.uploadTime;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.uploadBy;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.resourceLink;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.downloadUrl;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.source;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.resourceId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.firstSize;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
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
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.resolutionList;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.resolution;
        if (object != null) {
            n11 = object.hashCode();
        }
        return n9 + n11;
    }

    /*
     * WARNING - void declaration
     */
    public final boolean isCollection() {
        void var3_5;
        Integer n8 = this.type;
        boolean bl2 = false;
        if (n8 != null) {
            int bl = n8;
        } else {
            boolean bl = false;
            n8 = null;
        }
        boolean bl = true;
        if (var3_5 == bl) {
            bl2 = bl;
        }
        return bl2;
    }

    public final boolean isMultiResolution() {
        int n8;
        Object object = this.type;
        int n9 = 0;
        if (object != null) {
            n8 = (Integer)object;
        } else {
            n8 = 0;
            object = null;
        }
        if (n8 == 0) {
            object = this.resolutionList;
            int n10 = 1;
            if (object != null) {
                object = (Collection)object;
                n8 = object.isEmpty() ^ n10;
            } else {
                n8 = 0;
                object = null;
            }
            if (n8 != 0) {
                n9 = n10;
            }
        }
        return n9 != 0;
    }

    public final boolean isSingleResource() {
        int n8;
        Object object = this.type;
        int n9 = 0;
        if (object != null) {
            n8 = (Integer)object;
        } else {
            n8 = 0;
            object = null;
        }
        if (n8 == 0) {
            object = this.resolutionList;
            int n10 = 1;
            n8 = object != null ? (int)(object.isEmpty() ? 1 : 0) : n10;
            if (n8 != 0) {
                n9 = n10;
            }
        }
        return n9 != 0;
    }

    public final void setDownloadUrl(String string2) {
        this.downloadUrl = string2;
    }

    public final void setExtSubtitle(List list2) {
        this.extSubtitle = list2;
    }

    public final void setFirstSize(Long l8) {
        this.firstSize = l8;
    }

    public final void setPostId(String string2) {
        this.postId = string2;
    }

    public final void setResolution(Integer n8) {
        this.resolution = n8;
    }

    public final void setResolutionList(List list2) {
        this.resolutionList = list2;
    }

    public final void setResourceId(String string2) {
        this.resourceId = string2;
    }

    public final void setResourceLink(String string2) {
        this.resourceLink = string2;
    }

    public final void setSource(String string2) {
        this.source = string2;
    }

    public final void setTotalEpisode(Integer n8) {
        this.totalEpisode = n8;
    }

    public final void setTotalSize(Long l8) {
        this.totalSize = l8;
    }

    public final void setType(Integer n8) {
        this.type = n8;
    }

    public final void setUploadBy(String string2) {
        this.uploadBy = string2;
    }

    public final void setUploadTime(String string2) {
        this.uploadTime = string2;
    }

    public String toString() {
        Integer n8 = this.type;
        Integer n9 = this.totalEpisode;
        Long l8 = this.totalSize;
        String string2 = this.uploadTime;
        String string3 = this.uploadBy;
        String string4 = this.resourceLink;
        String string5 = this.downloadUrl;
        String string6 = this.source;
        String string7 = this.resourceId;
        Long l9 = this.firstSize;
        String string8 = this.postId;
        List list2 = this.extSubtitle;
        List list3 = this.resolutionList;
        Integer n10 = this.resolution;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ResourceDetectors(type=");
        stringBuilder.append(n8);
        stringBuilder.append(", totalEpisode=");
        stringBuilder.append(n9);
        stringBuilder.append(", totalSize=");
        stringBuilder.append(l8);
        stringBuilder.append(", uploadTime=");
        stringBuilder.append(string2);
        stringBuilder.append(", uploadBy=");
        stringBuilder.append(string3);
        stringBuilder.append(", resourceLink=");
        stringBuilder.append(string4);
        stringBuilder.append(", downloadUrl=");
        stringBuilder.append(string5);
        stringBuilder.append(", source=");
        stringBuilder.append(string6);
        stringBuilder.append(", resourceId=");
        stringBuilder.append(string7);
        stringBuilder.append(", firstSize=");
        stringBuilder.append(l9);
        stringBuilder.append(", postId=");
        stringBuilder.append(string8);
        stringBuilder.append(", extSubtitle=");
        stringBuilder.append(list2);
        stringBuilder.append(", resolutionList=");
        stringBuilder.append(list3);
        stringBuilder.append(", resolution=");
        stringBuilder.append(n10);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

