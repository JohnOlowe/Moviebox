/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.download;

import com.transsion.baselib.db.download.SubtitleBean$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

public final class SubtitleBean {
    public static final SubtitleBean$a Companion;
    public static final int STATUS_COMPLETED = 2;
    public static final int STATUS_ERROR = 1;
    public static final int STATUS_LOADING = 3;
    public static final int STATUS_NONE = 0;
    public static final int TYPE_INNER = 1;
    public static final int TYPE_LOCAL = 3;
    public static final int TYPE_OPEN_SUBTITLES = 4;
    public static final int TYPE_OPEN_SUBTITLES_NEW = 5;
    public static final int TYPE_SEARCH_DOWNLOAD = 2;
    private Long delayDuration;
    private int ep;
    private int errorCount;
    private String fileCharsetName;
    private boolean isSelect;
    private String lan;
    private String lanName;
    private String pageName;
    private String path;
    private String postId;
    private int resolution;
    private String resourceId;
    private int se;
    private Long size;
    private int status;
    private String subjectId;
    private String subtitleName;
    private int type;
    private String url;

    static {
        SubtitleBean$a subtitleBean$a;
        Companion = subtitleBean$a = new SubtitleBean$a(null);
    }

    public SubtitleBean(String string2, String string3, String string4, String string5, String string6, String string7, String string8, Long l8, Long l9, int n8, int n9, String string9, String string10, int n10, int n11, int n12) {
        Intrinsics.h(string2, "resourceId");
        Intrinsics.h(string7, "lanName");
        this.resourceId = string2;
        this.postId = string3;
        this.url = string4;
        this.path = string5;
        this.lan = string6;
        this.lanName = string7;
        this.subtitleName = string8;
        this.size = l8;
        this.delayDuration = l9;
        this.status = n8;
        this.type = n9;
        this.fileCharsetName = string9;
        this.subjectId = string10;
        this.ep = n10;
        this.se = n11;
        this.resolution = n12;
        this.pageName = "";
    }

    public /* synthetic */ SubtitleBean(String string2, String string3, String string4, String string5, String string6, String string7, String string8, Long l8, Long l9, int n8, int n9, String string9, String string10, int n10, int n11, int n12, int n13, DefaultConstructorMarker defaultConstructorMarker) {
        Long l10;
        Long l11;
        Object object;
        int n14 = n13;
        int n15 = n13 & 2;
        String string11 = "";
        String string12 = n15 != 0 ? string11 : string3;
        n15 = n14 & 4;
        String string13 = n15 != 0 ? string11 : string4;
        n15 = n14 & 8;
        String string14 = n15 != 0 ? string11 : string5;
        n15 = n14 & 0x10;
        String string15 = n15 != 0 ? string11 : string6;
        n15 = n14 & 0x40;
        String string16 = n15 != 0 ? string11 : string8;
        n15 = n14 & 0x80;
        long l12 = 0L;
        if (n15 != 0) {
            object = l12;
            l11 = object;
        } else {
            l11 = l8;
        }
        n15 = n14 & 0x100;
        if (n15 != 0) {
            object = l12;
            l10 = object;
        } else {
            l10 = l9;
        }
        n15 = n14 & 0x200;
        int n16 = n15 != 0 ? 0 : n8;
        n15 = n14 & 0x400;
        int n17 = n15 != 0 ? (n15 = 1) : n9;
        n15 = n14 & 0x800;
        Object object2 = n15 != 0 ? (object = Charsets.b.name()) : string9;
        n15 = n14 & 0x1000;
        String string17 = n15 != 0 ? string11 : string10;
        n15 = n14 & 0x2000;
        int n18 = n15 != 0 ? 0 : n10;
        n15 = n14 & 0x4000;
        int n19 = n15 != 0 ? 0 : n11;
        n15 = 32768;
        int n20 = (n14 &= n15) != 0 ? 0 : n12;
        this(string2, string12, string13, string14, string15, string7, string16, l11, l10, n16, n17, (String)object2, string17, n18, n19, n20);
    }

    public static /* synthetic */ SubtitleBean copy$default(SubtitleBean subtitleBean, String string2, String string3, String string4, String string5, String string6, String string7, String string8, Long l8, Long l9, int n8, int n9, String string9, String string10, int n10, int n11, int n12, int n13, Object object) {
        SubtitleBean subtitleBean2 = subtitleBean;
        int n14 = n13;
        int n15 = n13 & 1;
        String string11 = n15 != 0 ? subtitleBean.resourceId : string2;
        int n16 = n14 & 2;
        String string12 = n16 != 0 ? subtitleBean2.postId : string3;
        int n17 = n14 & 4;
        String string13 = n17 != 0 ? subtitleBean2.url : string4;
        int n18 = n14 & 8;
        String string14 = n18 != 0 ? subtitleBean2.path : string5;
        int n19 = n14 & 0x10;
        String string15 = n19 != 0 ? subtitleBean2.lan : string6;
        int n20 = n14 & 0x20;
        String string16 = n20 != 0 ? subtitleBean2.lanName : string7;
        int n21 = n14 & 0x40;
        String string17 = n21 != 0 ? subtitleBean2.subtitleName : string8;
        int n22 = n14 & 0x80;
        Long l10 = n22 != 0 ? subtitleBean2.size : l8;
        int n23 = n14 & 0x100;
        Long l11 = n23 != 0 ? subtitleBean2.delayDuration : l9;
        int n24 = n14 & 0x200;
        n24 = n24 != 0 ? subtitleBean2.status : n8;
        int n25 = n14 & 0x400;
        n25 = n25 != 0 ? subtitleBean2.type : n9;
        int n26 = n14 & 0x800;
        String string18 = n26 != 0 ? subtitleBean2.fileCharsetName : string9;
        int n27 = n14 & 0x1000;
        String string19 = n27 != 0 ? subtitleBean2.subjectId : string10;
        int n28 = n14 & 0x2000;
        n28 = n28 != 0 ? subtitleBean2.ep : n10;
        n10 = n28;
        n28 = n14 & 0x4000;
        n28 = n28 != 0 ? subtitleBean2.se : n11;
        int n29 = 32768;
        n14 = (n14 &= n29) != 0 ? subtitleBean2.resolution : n12;
        string2 = string11;
        string3 = string12;
        string4 = string13;
        string5 = string14;
        string6 = string15;
        string7 = string16;
        string8 = string17;
        l8 = l10;
        l9 = l11;
        n8 = n24;
        n9 = n25;
        string9 = string18;
        string10 = string19;
        n11 = n28;
        n12 = n14;
        return subtitleBean.copy(string11, string12, string13, string14, string15, string16, string17, l10, l11, n24, n25, string18, string19, n10, n28, n14);
    }

    public final String component1() {
        return this.resourceId;
    }

    public final int component10() {
        return this.status;
    }

    public final int component11() {
        return this.type;
    }

    public final String component12() {
        return this.fileCharsetName;
    }

    public final String component13() {
        return this.subjectId;
    }

    public final int component14() {
        return this.ep;
    }

    public final int component15() {
        return this.se;
    }

    public final int component16() {
        return this.resolution;
    }

    public final String component2() {
        return this.postId;
    }

    public final String component3() {
        return this.url;
    }

    public final String component4() {
        return this.path;
    }

    public final String component5() {
        return this.lan;
    }

    public final String component6() {
        return this.lanName;
    }

    public final String component7() {
        return this.subtitleName;
    }

    public final Long component8() {
        return this.size;
    }

    public final Long component9() {
        return this.delayDuration;
    }

    public final SubtitleBean copy(String string2, String string3, String string4, String string5, String string6, String string7, String string8, Long l8, Long l9, int n8, int n9, String string9, String string10, int n10, int n11, int n12) {
        Intrinsics.h(string2, "resourceId");
        Intrinsics.h(string7, "lanName");
        SubtitleBean subtitleBean = new SubtitleBean(string2, string3, string4, string5, string6, string7, string8, l8, l9, n8, n9, string9, string10, n10, n11, n12);
        return subtitleBean;
    }

    public boolean equals(Object object) {
        boolean bl;
        Object object2;
        boolean bl2 = true;
        if (this == object) {
            return bl2;
        }
        if (object != null) {
            object2 = object.getClass();
        } else {
            bl = false;
            object2 = null;
        }
        bl = Intrinsics.c(SubtitleBean.class, object2);
        if (!bl) {
            return false;
        }
        Intrinsics.f(object, "null cannot be cast to non-null type com.transsion.baselib.db.download.SubtitleBean");
        object = (SubtitleBean)object;
        object2 = this.resourceId;
        object = ((SubtitleBean)object).resourceId;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl2;
    }

    public final Long getDelayDuration() {
        return this.delayDuration;
    }

    public final String getDiffId() {
        return this.resourceId;
    }

    public final int getEp() {
        return this.ep;
    }

    public final int getErrorCount() {
        return this.errorCount;
    }

    public final String getFileCharsetName() {
        return this.fileCharsetName;
    }

    public final String getLan() {
        return this.lan;
    }

    public final String getLanName() {
        return this.lanName;
    }

    public final String getName() {
        String string2;
        int n8 = this.type;
        int n9 = 1;
        if (n8 == n9) {
            string2 = this.lanName;
        } else {
            string2 = this.subtitleName;
            if (string2 == null) {
                string2 = "";
            }
        }
        return string2;
    }

    public final String getPageName() {
        return this.pageName;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final int getResolution() {
        return this.resolution;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final int getSe() {
        return this.se;
    }

    public final Long getSize() {
        return this.size;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final String getSubtitleName() {
        return this.subtitleName;
    }

    public final int getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return this.resourceId.hashCode();
    }

    public final boolean isDownloaded() {
        int n8 = this.status;
        int n9 = 2;
        n8 = n8 == n9 ? 1 : 0;
        return n8 != 0;
    }

    public final boolean isInner() {
        int n8 = this.type;
        int n9 = 1;
        if (n8 != n9) {
            n9 = 0;
        }
        return n9 != 0;
    }

    public final boolean isOpensub() {
        int n8 = this.type;
        int n9 = 4;
        n8 = n8 != n9 && n8 != (n9 = 5) ? 0 : 1;
        return n8 != 0;
    }

    public final boolean isSelect() {
        return this.isSelect;
    }

    public final void setDelayDuration(Long l8) {
        this.delayDuration = l8;
    }

    public final void setEp(int n8) {
        this.ep = n8;
    }

    public final void setErrorCount(int n8) {
        this.errorCount = n8;
    }

    public final void setFileCharsetName(String string2) {
        this.fileCharsetName = string2;
    }

    public final void setLan(String string2) {
        this.lan = string2;
    }

    public final void setLanName(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.lanName = string2;
    }

    public final void setPageName(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.pageName = string2;
    }

    public final void setPath(String string2) {
        this.path = string2;
    }

    public final void setPostId(String string2) {
        this.postId = string2;
    }

    public final void setResolution(int n8) {
        this.resolution = n8;
    }

    public final void setResourceId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.resourceId = string2;
    }

    public final void setSe(int n8) {
        this.se = n8;
    }

    public final void setSelect(boolean bl) {
        this.isSelect = bl;
    }

    public final void setSize(Long l8) {
        this.size = l8;
    }

    public final void setStatus(int n8) {
        this.status = n8;
    }

    public final void setSubjectId(String string2) {
        this.subjectId = string2;
    }

    public final void setSubtitleName(String string2) {
        this.subtitleName = string2;
    }

    public final void setType(int n8) {
        this.type = n8;
    }

    public final void setUrl(String string2) {
        this.url = string2;
    }

    public String toString() {
        Object object = this;
        String string2 = this.resourceId;
        String string3 = this.postId;
        String string4 = this.url;
        String string5 = this.path;
        String string6 = this.lan;
        String string7 = this.lanName;
        String string8 = this.subtitleName;
        Long l8 = this.size;
        Long l9 = this.delayDuration;
        int n8 = this.status;
        int n9 = this.type;
        String string9 = this.fileCharsetName;
        String string10 = this.subjectId;
        int n10 = this.ep;
        int n11 = this.se;
        int n12 = this.resolution;
        object = new StringBuilder();
        ((StringBuilder)object).append("SubtitleBean(resourceId=");
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(", postId=");
        ((StringBuilder)object).append(string3);
        ((StringBuilder)object).append(", url=");
        ((StringBuilder)object).append(string4);
        ((StringBuilder)object).append(", path=");
        ((StringBuilder)object).append(string5);
        ((StringBuilder)object).append(", lan=");
        ((StringBuilder)object).append(string6);
        ((StringBuilder)object).append(", lanName=");
        ((StringBuilder)object).append(string7);
        ((StringBuilder)object).append(", subtitleName=");
        ((StringBuilder)object).append(string8);
        ((StringBuilder)object).append(", size=");
        ((StringBuilder)object).append(l8);
        ((StringBuilder)object).append(", delayDuration=");
        ((StringBuilder)object).append(l9);
        ((StringBuilder)object).append(", status=");
        ((StringBuilder)object).append(n8);
        ((StringBuilder)object).append(", type=");
        ((StringBuilder)object).append(n9);
        ((StringBuilder)object).append(", fileCharsetName=");
        ((StringBuilder)object).append(string9);
        ((StringBuilder)object).append(", subjectId=");
        ((StringBuilder)object).append(string10);
        ((StringBuilder)object).append(", ep=");
        ((StringBuilder)object).append(n10);
        ((StringBuilder)object).append(", se=");
        ((StringBuilder)object).append(n11);
        ((StringBuilder)object).append(", resolution=");
        ((StringBuilder)object).append(n12);
        ((StringBuilder)object).append(")");
        return ((StringBuilder)object).toString();
    }
}

