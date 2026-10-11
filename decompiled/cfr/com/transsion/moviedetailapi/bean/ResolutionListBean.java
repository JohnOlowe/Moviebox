/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class ResolutionListBean
implements Serializable {
    private String downloadUrl;
    private Integer ep;
    private Integer episode;
    private List extCaptions;
    private Integer linkType;
    private String postId;
    private Integer resolution;
    private String resourceId;
    private Integer se;
    private String size;
    private String sourceUrl;
    private String title;
    private String uploadBy;

    public ResolutionListBean(Integer n8, String string2, String string3, Integer n9, String string4, String string5, String string6, String string7, List list2, Integer n10, Integer n11, String string8, Integer n12) {
        this.episode = n8;
        this.title = string2;
        this.downloadUrl = string3;
        this.linkType = n9;
        this.size = string4;
        this.uploadBy = string5;
        this.resourceId = string6;
        this.postId = string7;
        this.extCaptions = list2;
        this.se = n10;
        this.ep = n11;
        this.sourceUrl = string8;
        this.resolution = n12;
    }

    public static /* synthetic */ ResolutionListBean copy$default(ResolutionListBean resolutionListBean, Integer n8, String string2, String string3, Integer n9, String string4, String string5, String string6, String string7, List list2, Integer n10, Integer n11, String string8, Integer n12, int n13, Object object) {
        ResolutionListBean resolutionListBean2 = resolutionListBean;
        int n14 = n13;
        int n15 = n13 & 1;
        Integer n16 = n15 != 0 ? resolutionListBean.episode : n8;
        int n17 = n14 & 2;
        String string9 = n17 != 0 ? resolutionListBean2.title : string2;
        int n18 = n14 & 4;
        String string10 = n18 != 0 ? resolutionListBean2.downloadUrl : string3;
        int n19 = n14 & 8;
        Integer n20 = n19 != 0 ? resolutionListBean2.linkType : n9;
        int n21 = n14 & 0x10;
        String string11 = n21 != 0 ? resolutionListBean2.size : string4;
        int n22 = n14 & 0x20;
        String string12 = n22 != 0 ? resolutionListBean2.uploadBy : string5;
        int n23 = n14 & 0x40;
        String string13 = n23 != 0 ? resolutionListBean2.resourceId : string6;
        int n24 = n14 & 0x80;
        String string14 = n24 != 0 ? resolutionListBean2.postId : string7;
        int n25 = n14 & 0x100;
        List list3 = n25 != 0 ? resolutionListBean2.extCaptions : list2;
        int n26 = n14 & 0x200;
        Integer n27 = n26 != 0 ? resolutionListBean2.se : n10;
        int n28 = n14 & 0x400;
        Integer n29 = n28 != 0 ? resolutionListBean2.ep : n11;
        int n30 = n14 & 0x800;
        String string15 = n30 != 0 ? resolutionListBean2.sourceUrl : string8;
        Integer n31 = (n14 &= 0x1000) != 0 ? resolutionListBean2.resolution : n12;
        n8 = n16;
        string2 = string9;
        string3 = string10;
        n9 = n20;
        string4 = string11;
        string5 = string12;
        string6 = string13;
        string7 = string14;
        list2 = list3;
        n10 = n27;
        n11 = n29;
        string8 = string15;
        n12 = n31;
        return resolutionListBean.copy(n16, string9, string10, n20, string11, string12, string13, string14, list3, n27, n29, string15, n31);
    }

    public final Integer component1() {
        return this.episode;
    }

    public final Integer component10() {
        return this.se;
    }

    public final Integer component11() {
        return this.ep;
    }

    public final String component12() {
        return this.sourceUrl;
    }

    public final Integer component13() {
        return this.resolution;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.downloadUrl;
    }

    public final Integer component4() {
        return this.linkType;
    }

    public final String component5() {
        return this.size;
    }

    public final String component6() {
        return this.uploadBy;
    }

    public final String component7() {
        return this.resourceId;
    }

    public final String component8() {
        return this.postId;
    }

    public final List component9() {
        return this.extCaptions;
    }

    public final ResolutionListBean copy(Integer n8, String string2, String string3, Integer n9, String string4, String string5, String string6, String string7, List list2, Integer n10, Integer n11, String string8, Integer n12) {
        ResolutionListBean resolutionListBean = new ResolutionListBean(n8, string2, string3, n9, string4, string5, string6, string7, list2, n10, n11, string8, n12);
        return resolutionListBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ResolutionListBean;
        if (!bl2) {
            return false;
        }
        object = (ResolutionListBean)object;
        Object object2 = this.episode;
        Object object3 = ((ResolutionListBean)object).episode;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.title;
        object3 = ((ResolutionListBean)object).title;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.downloadUrl;
        object3 = ((ResolutionListBean)object).downloadUrl;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.linkType;
        object3 = ((ResolutionListBean)object).linkType;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.size;
        object3 = ((ResolutionListBean)object).size;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.uploadBy;
        object3 = ((ResolutionListBean)object).uploadBy;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.resourceId;
        object3 = ((ResolutionListBean)object).resourceId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.postId;
        object3 = ((ResolutionListBean)object).postId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.extCaptions;
        object3 = ((ResolutionListBean)object).extCaptions;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.se;
        object3 = ((ResolutionListBean)object).se;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ep;
        object3 = ((ResolutionListBean)object).ep;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.sourceUrl;
        object3 = ((ResolutionListBean)object).sourceUrl;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.resolution;
        object = ((ResolutionListBean)object).resolution;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    public final Integer getEp() {
        return this.ep;
    }

    public final Integer getEpisode() {
        return this.episode;
    }

    public final List getExtCaptions() {
        return this.extCaptions;
    }

    public final Integer getLinkType() {
        return this.linkType;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final Integer getResolution() {
        return this.resolution;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final Integer getSe() {
        return this.se;
    }

    public final String getSize() {
        return this.size;
    }

    public final String getSourceUrl() {
        return this.sourceUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUploadBy() {
        return this.uploadBy;
    }

    public int hashCode() {
        int n8;
        int n9;
        Integer n10 = this.episode;
        int n11 = 0;
        if (n10 == null) {
            n9 = 0;
            n10 = null;
        } else {
            n9 = ((Object)n10).hashCode();
        }
        n9 *= 31;
        Object object = this.title;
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
        object = this.linkType;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.size;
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
        object = this.resourceId;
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
        object = this.extCaptions;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.se;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.ep;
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
        object = this.resolution;
        if (object != null) {
            n11 = object.hashCode();
        }
        return n9 + n11;
    }

    public final void setDownloadUrl(String string2) {
        this.downloadUrl = string2;
    }

    public final void setEp(Integer n8) {
        this.ep = n8;
    }

    public final void setEpisode(Integer n8) {
        this.episode = n8;
    }

    public final void setExtCaptions(List list2) {
        this.extCaptions = list2;
    }

    public final void setLinkType(Integer n8) {
        this.linkType = n8;
    }

    public final void setPostId(String string2) {
        this.postId = string2;
    }

    public final void setResolution(Integer n8) {
        this.resolution = n8;
    }

    public final void setResourceId(String string2) {
        this.resourceId = string2;
    }

    public final void setSe(Integer n8) {
        this.se = n8;
    }

    public final void setSize(String string2) {
        this.size = string2;
    }

    public final void setSourceUrl(String string2) {
        this.sourceUrl = string2;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public final void setUploadBy(String string2) {
        this.uploadBy = string2;
    }

    public String toString() {
        Integer n8 = this.episode;
        String string2 = this.title;
        String string3 = this.downloadUrl;
        Integer n9 = this.linkType;
        String string4 = this.size;
        String string5 = this.uploadBy;
        String string6 = this.resourceId;
        String string7 = this.postId;
        List list2 = this.extCaptions;
        Integer n10 = this.se;
        Integer n11 = this.ep;
        String string8 = this.sourceUrl;
        Integer n12 = this.resolution;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ResolutionListBean(episode=");
        stringBuilder.append(n8);
        stringBuilder.append(", title=");
        stringBuilder.append(string2);
        stringBuilder.append(", downloadUrl=");
        stringBuilder.append(string3);
        stringBuilder.append(", linkType=");
        stringBuilder.append(n9);
        stringBuilder.append(", size=");
        stringBuilder.append(string4);
        stringBuilder.append(", uploadBy=");
        stringBuilder.append(string5);
        stringBuilder.append(", resourceId=");
        stringBuilder.append(string6);
        stringBuilder.append(", postId=");
        stringBuilder.append(string7);
        stringBuilder.append(", extCaptions=");
        stringBuilder.append(list2);
        stringBuilder.append(", se=");
        stringBuilder.append(n10);
        stringBuilder.append(", ep=");
        stringBuilder.append(n11);
        stringBuilder.append(", sourceUrl=");
        stringBuilder.append(string8);
        stringBuilder.append(", resolution=");
        stringBuilder.append(n12);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

