/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi;

import android.text.TextUtils;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.VipInfo;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class DownloadItem
implements Serializable {
    private Long duration;
    private int ep;
    private Integer epse;
    private List extSubtitle;
    private int linkType;
    private String memberIcon;
    private String name;
    private String postId;
    private Integer requireMemberType;
    private Integer resolution;
    private String resourceId;
    private int se;
    private Long size;
    private String sourceUrl;
    private transient Integer status;
    private String uploadBy;
    private String url;
    private VipInfo vipInfo;

    public DownloadItem(String string2, String string3, String string4, int n8, Long l8, String string5, String string6, Integer n9, List list2, int n10, int n11, Integer n12, String string7, Integer n13, Integer n14, String string8, VipInfo vipInfo) {
        this.resourceId = string2;
        this.name = string3;
        this.url = string4;
        this.linkType = n8;
        this.size = l8;
        this.uploadBy = string5;
        this.postId = string6;
        this.epse = n9;
        this.extSubtitle = list2;
        this.se = n10;
        this.ep = n11;
        this.status = n12;
        this.sourceUrl = string7;
        this.resolution = n13;
        this.requireMemberType = n14;
        this.memberIcon = string8;
        this.vipInfo = vipInfo;
    }

    public /* synthetic */ DownloadItem(String string2, String string3, String string4, int n8, Long l8, String string5, String string6, Integer n9, List list2, int n10, int n11, Integer n12, String string7, Integer n13, Integer n14, String string8, VipInfo vipInfo, int n15, DefaultConstructorMarker defaultConstructorMarker) {
        Integer n16;
        int n17 = n15;
        n17 = n15 & 0x80;
        if (n17 != 0) {
            Integer n18;
            n17 = 0;
            n16 = n18 = Integer.valueOf(0);
        } else {
            n16 = n9;
        }
        this(string2, string3, string4, n8, l8, string5, string6, n16, list2, n10, n11, n12, string7, n13, n14, string8, vipInfo);
    }

    public static /* synthetic */ DownloadItem copy$default(DownloadItem downloadItem, String string2, String string3, String string4, int n8, Long l8, String string5, String string6, Integer n9, List list2, int n10, int n11, Integer n12, String string7, Integer n13, Integer n14, String object, VipInfo vipInfo, int n15, Object object2) {
        DownloadItem downloadItem2 = downloadItem;
        int n16 = n15;
        int n17 = n15 & 1;
        String string8 = n17 != 0 ? downloadItem.resourceId : string2;
        int n18 = n16 & 2;
        String string9 = n18 != 0 ? downloadItem2.name : string3;
        int n19 = n16 & 4;
        String string10 = n19 != 0 ? downloadItem2.url : string4;
        int n20 = n16 & 8;
        n20 = n20 != 0 ? downloadItem2.linkType : n8;
        int n21 = n16 & 0x10;
        Long l9 = n21 != 0 ? downloadItem2.size : l8;
        int n22 = n16 & 0x20;
        String string11 = n22 != 0 ? downloadItem2.uploadBy : string5;
        int n23 = n16 & 0x40;
        String string12 = n23 != 0 ? downloadItem2.postId : string6;
        int n24 = n16 & 0x80;
        Integer n25 = n24 != 0 ? downloadItem2.epse : n9;
        int n26 = n16 & 0x100;
        List list3 = n26 != 0 ? downloadItem2.extSubtitle : list2;
        int n27 = n16 & 0x200;
        n27 = n27 != 0 ? downloadItem2.se : n10;
        int n28 = n16 & 0x400;
        n28 = n28 != 0 ? downloadItem2.ep : n11;
        int n29 = n16 & 0x800;
        Integer n30 = n29 != 0 ? downloadItem2.status : n12;
        int n31 = n16 & 0x1000;
        String string13 = n31 != 0 ? downloadItem2.sourceUrl : string7;
        int n32 = n16 & 0x2000;
        Object object3 = n32 != 0 ? downloadItem2.resolution : n13;
        n13 = object3;
        n32 = n16 & 0x4000;
        object3 = n32 != 0 ? downloadItem2.requireMemberType : n14;
        int n33 = n16 & 0x8000;
        n14 = object3;
        object3 = n33 != 0 ? downloadItem2.memberIcon : object;
        n33 = 65536;
        VipInfo vipInfo2 = (n16 &= n33) != 0 ? downloadItem2.vipInfo : vipInfo;
        string2 = string8;
        string3 = string9;
        string4 = string10;
        n8 = n20;
        l8 = l9;
        string5 = string11;
        string6 = string12;
        n9 = n25;
        list2 = list3;
        n10 = n27;
        n11 = n28;
        n12 = n30;
        string7 = string13;
        object = object3;
        vipInfo = vipInfo2;
        return downloadItem.copy(string8, string9, string10, n20, l9, string11, string12, n25, list3, n27, n28, n30, string13, n13, n14, (String)object3, vipInfo2);
    }

    public static /* synthetic */ void getEpse$annotations() {
    }

    public final String component1() {
        return this.resourceId;
    }

    public final int component10() {
        return this.se;
    }

    public final int component11() {
        return this.ep;
    }

    public final Integer component12() {
        return this.status;
    }

    public final String component13() {
        return this.sourceUrl;
    }

    public final Integer component14() {
        return this.resolution;
    }

    public final Integer component15() {
        return this.requireMemberType;
    }

    public final String component16() {
        return this.memberIcon;
    }

    public final VipInfo component17() {
        return this.vipInfo;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.url;
    }

    public final int component4() {
        return this.linkType;
    }

    public final Long component5() {
        return this.size;
    }

    public final String component6() {
        return this.uploadBy;
    }

    public final String component7() {
        return this.postId;
    }

    public final Integer component8() {
        return this.epse;
    }

    public final List component9() {
        return this.extSubtitle;
    }

    public final DownloadItem copy(String string2, String string3, String string4, int n8, Long l8, String string5, String string6, Integer n9, List list2, int n10, int n11, Integer n12, String string7, Integer n13, Integer n14, String string8, VipInfo vipInfo) {
        DownloadItem downloadItem = new DownloadItem(string2, string3, string4, n8, l8, string5, string6, n9, list2, n10, n11, n12, string7, n13, n14, string8, vipInfo);
        return downloadItem;
    }

    public boolean equals(Object object) {
        boolean bl;
        String string2;
        boolean bl2 = object instanceof DownloadItem;
        boolean bl3 = false;
        if (bl2 && !(bl2 = TextUtils.isEmpty(string2 = this.resourceId)) && (bl = TextUtils.equals(string2 = this.resourceId, (CharSequence)(object = ((DownloadItem)object).resourceId)))) {
            bl3 = true;
        }
        return bl3;
    }

    public final Long getDuration() {
        return this.duration;
    }

    public final int getEp() {
        return this.ep;
    }

    public final Integer getEpse() {
        return this.epse;
    }

    public final List getExtSubtitle() {
        return this.extSubtitle;
    }

    public final int getLinkType() {
        return this.linkType;
    }

    public final String getMemberIcon() {
        return this.memberIcon;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final Integer getRequireMemberType() {
        return this.requireMemberType;
    }

    public final Integer getResolution() {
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

    public final String getSourceUrl() {
        return this.sourceUrl;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final String getUploadBy() {
        return this.uploadBy;
    }

    public final String getUrl() {
        return this.url;
    }

    public final VipInfo getVipInfo() {
        return this.vipInfo;
    }

    public int hashCode() {
        int n8;
        String string2 = this.resourceId;
        if (string2 != null) {
            n8 = string2.hashCode();
        } else {
            n8 = 0;
            string2 = null;
        }
        return n8;
    }

    public final void setDuration(Long l8) {
        this.duration = l8;
    }

    public final void setEp(int n8) {
        this.ep = n8;
    }

    public final void setEpse(Integer n8) {
        this.epse = n8;
    }

    public final void setExtSubtitle(List list2) {
        this.extSubtitle = list2;
    }

    public final void setLinkType(int n8) {
        this.linkType = n8;
    }

    public final void setMemberIcon(String string2) {
        this.memberIcon = string2;
    }

    public final void setName(String string2) {
        this.name = string2;
    }

    public final void setPostId(String string2) {
        this.postId = string2;
    }

    public final void setRequireMemberType(Integer n8) {
        this.requireMemberType = n8;
    }

    public final void setResolution(Integer n8) {
        this.resolution = n8;
    }

    public final void setResourceId(String string2) {
        this.resourceId = string2;
    }

    public final void setSe(int n8) {
        this.se = n8;
    }

    public final void setSize(Long l8) {
        this.size = l8;
    }

    public final void setSourceUrl(String string2) {
        this.sourceUrl = string2;
    }

    public final void setStatus(Integer n8) {
        this.status = n8;
    }

    public final void setUploadBy(String string2) {
        this.uploadBy = string2;
    }

    public final void setUrl(String string2) {
        this.url = string2;
    }

    public final void setVipInfo(VipInfo vipInfo) {
        this.vipInfo = vipInfo;
    }

    public final DownloadBean toDownloadBean() {
        int n8;
        Object object;
        DownloadItem downloadItem = this;
        Object object2 = this.url;
        String string2 = "";
        Object object3 = object2 == null ? string2 : object2;
        object2 = downloadItem.resourceId;
        Object object4 = object2 == null ? string2 : object2;
        object2 = downloadItem.name;
        Object object5 = object2 == null ? string2 : object2;
        Long l8 = downloadItem.size;
        char c9 = (char)-1;
        long l9 = 0L;
        long l10 = 0L;
        long l11 = 0L;
        long l12 = 0L;
        long l13 = 0L;
        long l14 = 0L;
        long l15 = 0L;
        int n9 = -32;
        int n10 = -1;
        String string3 = "";
        object2 = object;
        DownloadBean downloadBean = object;
        object = object5;
        ((DownloadBean)object2)((String)object3, (String)object4, (String)object5, string3, l8, null, null, null, null, null, l9, 0, 0, 0, l10, l11, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, l12, 0, 0, null, null, l13, null, null, l14, 0, l15, null, 0, null, null, false, false, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, n9, n10, c9, null);
        object2 = downloadItem.uploadBy;
        if (object2 == null) {
            object2 = string2;
        }
        object3 = downloadBean;
        downloadBean.setUploadBy((String)object2);
        object2 = downloadItem.sourceUrl;
        if (object2 == null) {
            object2 = string2;
        }
        ((DownloadBean)object3).setSourceUrl((String)object2);
        object2 = downloadItem.postId;
        ((DownloadBean)object3).setPostId((String)object2);
        object2 = downloadItem.epse;
        int n11 = 0;
        object4 = null;
        if (object2 != null) {
            n8 = (Integer)object2;
        } else {
            n8 = 0;
            object2 = null;
        }
        ((DownloadBean)object3).setEpse(n8);
        n8 = downloadItem.ep;
        ((DownloadBean)object3).setEp(n8);
        n8 = downloadItem.se;
        ((DownloadBean)object3).setSe(n8);
        object2 = downloadItem.duration;
        ((DownloadBean)object3).setDuration((Long)object2);
        object2 = downloadItem.resolution;
        if (object2 != null) {
            n11 = (Integer)object2;
        }
        ((DownloadBean)object3).setResolution(n11);
        return object3;
    }

    public String toString() {
        Serializable serializable = this;
        Object object = this.resourceId;
        String string2 = this.name;
        String string3 = this.url;
        int n8 = this.linkType;
        Long l8 = this.size;
        String string4 = this.uploadBy;
        String string5 = this.postId;
        Integer n9 = this.epse;
        List list2 = this.extSubtitle;
        int n10 = this.se;
        int n11 = this.ep;
        Integer n12 = this.status;
        String string6 = this.sourceUrl;
        Integer n13 = this.resolution;
        Integer n14 = this.requireMemberType;
        String string7 = this.memberIcon;
        VipInfo vipInfo = this.vipInfo;
        serializable = new StringBuilder();
        ((StringBuilder)serializable).append("DownloadItem(resourceId=");
        ((StringBuilder)serializable).append((String)object);
        ((StringBuilder)serializable).append(", name=");
        ((StringBuilder)serializable).append(string2);
        ((StringBuilder)serializable).append(", url=");
        ((StringBuilder)serializable).append(string3);
        ((StringBuilder)serializable).append(", linkType=");
        ((StringBuilder)serializable).append(n8);
        ((StringBuilder)serializable).append(", size=");
        ((StringBuilder)serializable).append(l8);
        ((StringBuilder)serializable).append(", uploadBy=");
        ((StringBuilder)serializable).append(string4);
        ((StringBuilder)serializable).append(", postId=");
        ((StringBuilder)serializable).append(string5);
        ((StringBuilder)serializable).append(", epse=");
        ((StringBuilder)serializable).append(n9);
        ((StringBuilder)serializable).append(", extSubtitle=");
        ((StringBuilder)serializable).append(list2);
        ((StringBuilder)serializable).append(", se=");
        ((StringBuilder)serializable).append(n10);
        ((StringBuilder)serializable).append(", ep=");
        ((StringBuilder)serializable).append(n11);
        ((StringBuilder)serializable).append(", status=");
        ((StringBuilder)serializable).append(n12);
        ((StringBuilder)serializable).append(", sourceUrl=");
        ((StringBuilder)serializable).append(string6);
        ((StringBuilder)serializable).append(", resolution=");
        ((StringBuilder)serializable).append(n13);
        ((StringBuilder)serializable).append(", requireMemberType=");
        object = n14;
        ((StringBuilder)serializable).append(n14);
        ((StringBuilder)serializable).append(", memberIcon=");
        object = string7;
        ((StringBuilder)serializable).append(string7);
        ((StringBuilder)serializable).append(", vipInfo=");
        object = vipInfo;
        ((StringBuilder)serializable).append(vipInfo);
        ((StringBuilder)serializable).append(")");
        return ((StringBuilder)serializable).toString();
    }
}

