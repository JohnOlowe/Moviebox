/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.bean;

import android.text.TextUtils;
import com.transsion.shorttv.bean.ShortTVItem;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class DownloadItem
implements Serializable {
    private Long duration;
    private int ep;
    private transient ShortTVItem episodeItem;
    private Integer epse;
    private transient boolean isCheck;
    private int linkType;
    private String memberIcon;
    private String name;
    private transient int position;
    private String postId;
    private Integer requireMemberType;
    private Integer resolution;
    private String resourceId;
    private int se;
    private Long size;
    private String sourceUrl;
    private transient int status;
    private transient String taskId;
    private String uploadBy;
    private String url;

    public DownloadItem(String string2, String string3, String string4, int n8, Long l8, String string5, String string6, Integer n9, int n10, int n11, int n12, String string7, Integer n13, Integer n14, String string8) {
        this.resourceId = string2;
        this.name = string3;
        this.url = string4;
        this.linkType = n8;
        this.size = l8;
        this.uploadBy = string5;
        this.postId = string6;
        this.epse = n9;
        this.se = n10;
        this.ep = n11;
        this.status = n12;
        this.sourceUrl = string7;
        this.resolution = n13;
        this.requireMemberType = n14;
        this.memberIcon = string8;
        this.position = -1;
        this.taskId = "";
    }

    public /* synthetic */ DownloadItem(String string2, String string3, String string4, int n8, Long l8, String string5, String string6, Integer n9, int n10, int n11, int n12, String string7, Integer n13, Integer n14, String string8, int n15, DefaultConstructorMarker defaultConstructorMarker) {
        Integer n16;
        int n17 = n15;
        int n18 = n15 & 0x80;
        Integer n19 = n18 != 0 ? (n16 = Integer.valueOf(0)) : n9;
        int n20 = (n17 &= 0x400) != 0 ? 0 : n12;
        this(string2, string3, string4, n8, l8, string5, string6, n19, n10, n11, n20, string7, n13, n14, string8);
    }

    public static /* synthetic */ DownloadItem copy$default(DownloadItem downloadItem, String string2, String string3, String string4, int n8, Long l8, String string5, String string6, Integer n9, int n10, int n11, int n12, String string7, Integer n13, Integer n14, String string8, int n15, Object object) {
        DownloadItem downloadItem2 = downloadItem;
        int n16 = n15;
        int n17 = n15 & 1;
        String string9 = n17 != 0 ? downloadItem.resourceId : string2;
        int n18 = n16 & 2;
        String string10 = n18 != 0 ? downloadItem2.name : string3;
        int n19 = n16 & 4;
        String string11 = n19 != 0 ? downloadItem2.url : string4;
        int n20 = n16 & 8;
        n20 = n20 != 0 ? downloadItem2.linkType : n8;
        int n21 = n16 & 0x10;
        Long l9 = n21 != 0 ? downloadItem2.size : l8;
        int n22 = n16 & 0x20;
        String string12 = n22 != 0 ? downloadItem2.uploadBy : string5;
        int n23 = n16 & 0x40;
        String string13 = n23 != 0 ? downloadItem2.postId : string6;
        int n24 = n16 & 0x80;
        Integer n25 = n24 != 0 ? downloadItem2.epse : n9;
        int n26 = n16 & 0x100;
        n26 = n26 != 0 ? downloadItem2.se : n10;
        int n27 = n16 & 0x200;
        n27 = n27 != 0 ? downloadItem2.ep : n11;
        int n28 = n16 & 0x400;
        n28 = n28 != 0 ? downloadItem2.status : n12;
        int n29 = n16 & 0x800;
        String string14 = n29 != 0 ? downloadItem2.sourceUrl : string7;
        int n30 = n16 & 0x1000;
        Integer n31 = n30 != 0 ? downloadItem2.resolution : n13;
        int n32 = n16 & 0x2000;
        Integer n33 = n32 != 0 ? downloadItem2.requireMemberType : n14;
        String string15 = (n16 &= 0x4000) != 0 ? downloadItem2.memberIcon : string8;
        string2 = string9;
        string3 = string10;
        string4 = string11;
        n8 = n20;
        l8 = l9;
        string5 = string12;
        string6 = string13;
        n9 = n25;
        n10 = n26;
        n11 = n27;
        n12 = n28;
        string7 = string14;
        n13 = n31;
        n14 = n33;
        string8 = string15;
        return downloadItem.copy(string9, string10, string11, n20, l9, string12, string13, n25, n26, n27, n28, string14, n31, n33, string15);
    }

    public static /* synthetic */ void getEpse$annotations() {
    }

    public final String component1() {
        return this.resourceId;
    }

    public final int component10() {
        return this.ep;
    }

    public final int component11() {
        return this.status;
    }

    public final String component12() {
        return this.sourceUrl;
    }

    public final Integer component13() {
        return this.resolution;
    }

    public final Integer component14() {
        return this.requireMemberType;
    }

    public final String component15() {
        return this.memberIcon;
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

    public final int component9() {
        return this.se;
    }

    public final DownloadItem copy(String string2, String string3, String string4, int n8, Long l8, String string5, String string6, Integer n9, int n10, int n11, int n12, String string7, Integer n13, Integer n14, String string8) {
        DownloadItem downloadItem = new DownloadItem(string2, string3, string4, n8, l8, string5, string6, n9, n10, n11, n12, string7, n13, n14, string8);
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

    public final ShortTVItem getEpisodeItem() {
        return this.episodeItem;
    }

    public final Integer getEpse() {
        return this.epse;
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

    public final int getPosition() {
        return this.position;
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

    public final int getStatus() {
        return this.status;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getUploadBy() {
        return this.uploadBy;
    }

    public final String getUrl() {
        return this.url;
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

    public final boolean isAvailable() {
        int n8;
        int n9 = this.status;
        n9 = n9 != 0 && n9 != (n8 = 7) ? 1 : 0;
        return n9 != 0;
    }

    public final boolean isCheck() {
        return this.isCheck;
    }

    public final void setCheck(boolean bl) {
        this.isCheck = bl;
    }

    public final void setDuration(Long l8) {
        this.duration = l8;
    }

    public final void setEp(int n8) {
        this.ep = n8;
    }

    public final void setEpisodeItem(ShortTVItem shortTVItem) {
        this.episodeItem = shortTVItem;
    }

    public final void setEpse(Integer n8) {
        this.epse = n8;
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

    public final void setPosition(int n8) {
        this.position = n8;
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

    public final void setStatus(int n8) {
        this.status = n8;
    }

    public final void setTaskId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.taskId = string2;
    }

    public final void setUploadBy(String string2) {
        this.uploadBy = string2;
    }

    public final void setUrl(String string2) {
        this.url = string2;
    }

    public String toString() {
        Serializable serializable = this;
        String string2 = this.resourceId;
        String string3 = this.name;
        String string4 = this.url;
        int n8 = this.linkType;
        Long l8 = this.size;
        String string5 = this.uploadBy;
        String string6 = this.postId;
        Integer n9 = this.epse;
        int n10 = this.se;
        int n11 = this.ep;
        int n12 = this.status;
        String string7 = this.sourceUrl;
        Integer n13 = this.resolution;
        Integer n14 = this.requireMemberType;
        String string8 = this.memberIcon;
        serializable = new StringBuilder();
        ((StringBuilder)serializable).append("DownloadItem(resourceId=");
        ((StringBuilder)serializable).append(string2);
        ((StringBuilder)serializable).append(", name=");
        ((StringBuilder)serializable).append(string3);
        ((StringBuilder)serializable).append(", url=");
        ((StringBuilder)serializable).append(string4);
        ((StringBuilder)serializable).append(", linkType=");
        ((StringBuilder)serializable).append(n8);
        ((StringBuilder)serializable).append(", size=");
        ((StringBuilder)serializable).append(l8);
        ((StringBuilder)serializable).append(", uploadBy=");
        ((StringBuilder)serializable).append(string5);
        ((StringBuilder)serializable).append(", postId=");
        ((StringBuilder)serializable).append(string6);
        ((StringBuilder)serializable).append(", epse=");
        ((StringBuilder)serializable).append(n9);
        ((StringBuilder)serializable).append(", se=");
        ((StringBuilder)serializable).append(n10);
        ((StringBuilder)serializable).append(", ep=");
        ((StringBuilder)serializable).append(n11);
        ((StringBuilder)serializable).append(", status=");
        ((StringBuilder)serializable).append(n12);
        ((StringBuilder)serializable).append(", sourceUrl=");
        ((StringBuilder)serializable).append(string7);
        ((StringBuilder)serializable).append(", resolution=");
        ((StringBuilder)serializable).append(n13);
        ((StringBuilder)serializable).append(", requireMemberType=");
        ((StringBuilder)serializable).append(n14);
        ((StringBuilder)serializable).append(", memberIcon=");
        string2 = string8;
        ((StringBuilder)serializable).append(string8);
        ((StringBuilder)serializable).append(")");
        return ((StringBuilder)serializable).toString();
    }
}

