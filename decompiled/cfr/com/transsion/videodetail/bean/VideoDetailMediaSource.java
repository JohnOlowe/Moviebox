/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.bean;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.VipInfo;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class VideoDetailMediaSource
implements Serializable {
    private DownloadBean downloadBean;
    private final int ep;
    private String name;
    private final int se;
    private List streams;
    private final String subjectId;
    private VipInfo vipInfo;

    public VideoDetailMediaSource(String string2, int n8, int n9, List list2, VipInfo vipInfo) {
        Intrinsics.h(string2, "subjectId");
        this.subjectId = string2;
        this.se = n8;
        this.ep = n9;
        this.streams = list2;
        this.vipInfo = vipInfo;
    }

    public /* synthetic */ VideoDetailMediaSource(String string2, int n8, int n9, List list2, VipInfo vipInfo, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        int n11 = n10 & 8;
        List list3 = n11 != 0 ? null : list2;
        int n12 = n10 & 0x10;
        VipInfo vipInfo2 = n12 != 0 ? null : vipInfo;
        this(string2, n8, n9, list3, vipInfo2);
    }

    public static /* synthetic */ VideoDetailMediaSource copy$default(VideoDetailMediaSource videoDetailMediaSource, String string2, int n8, int n9, List list2, VipInfo vipInfo, int n10, Object object) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            string2 = videoDetailMediaSource.subjectId;
        }
        if ((n11 = n10 & 2) != 0) {
            n8 = videoDetailMediaSource.se;
        }
        n11 = n8;
        n8 = n10 & 4;
        if (n8 != 0) {
            n9 = videoDetailMediaSource.ep;
        }
        int n12 = n9;
        n8 = n10 & 8;
        if (n8 != 0) {
            list2 = videoDetailMediaSource.streams;
        }
        List list3 = list2;
        n8 = n10 & 0x10;
        if (n8 != 0) {
            vipInfo = videoDetailMediaSource.vipInfo;
        }
        return videoDetailMediaSource.copy(string2, n11, n12, list3, vipInfo);
    }

    public final String component1() {
        return this.subjectId;
    }

    public final int component2() {
        return this.se;
    }

    public final int component3() {
        return this.ep;
    }

    public final List component4() {
        return this.streams;
    }

    public final VipInfo component5() {
        return this.vipInfo;
    }

    public final VideoDetailMediaSource copy(String string2, int n8, int n9, List list2, VipInfo vipInfo) {
        Intrinsics.h(string2, "subjectId");
        VideoDetailMediaSource videoDetailMediaSource = new VideoDetailMediaSource(string2, n8, n9, list2, vipInfo);
        return videoDetailMediaSource;
    }

    public boolean equals(Object object) {
        int n8;
        Object object2;
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        if (object != null) {
            object2 = object.getClass();
        } else {
            n8 = 0;
            object2 = null;
        }
        n8 = Intrinsics.c(VideoDetailMediaSource.class, object2);
        if (n8 == 0) {
            return false;
        }
        Intrinsics.f(object, "null cannot be cast to non-null type com.transsion.videodetail.bean.VideoDetailMediaSource");
        object = (VideoDetailMediaSource)object;
        object2 = this.subjectId;
        String string2 = ((VideoDetailMediaSource)object).subjectId;
        n8 = Intrinsics.c(object2, string2);
        if (n8 == 0) {
            return false;
        }
        n8 = this.se;
        int n9 = ((VideoDetailMediaSource)object).se;
        if (n8 != n9) {
            return false;
        }
        n8 = this.ep;
        int n10 = ((VideoDetailMediaSource)object).ep;
        if (n8 != n10) {
            bl = false;
        }
        return bl;
    }

    public final DownloadBean getDownloadBean() {
        return this.downloadBean;
    }

    public final int getEp() {
        return this.ep;
    }

    public final String getName() {
        return this.name;
    }

    public final int getSe() {
        return this.se;
    }

    public final List getStreams() {
        return this.streams;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final VipInfo getVipInfo() {
        return this.vipInfo;
    }

    public int hashCode() {
        int n8 = this.subjectId.hashCode() * 31;
        int n9 = this.se;
        n8 = (n8 + n9) * 31;
        n9 = this.ep;
        return n8 + n9;
    }

    public final void setDownloadBean(DownloadBean downloadBean) {
        this.downloadBean = downloadBean;
    }

    public final void setName(String string2) {
        this.name = string2;
    }

    public final void setStreams(List list2) {
        this.streams = list2;
    }

    public final void setVipInfo(VipInfo vipInfo) {
        this.vipInfo = vipInfo;
    }

    public String toString() {
        String string2 = this.subjectId;
        int n8 = this.se;
        int n9 = this.ep;
        List list2 = this.streams;
        VipInfo vipInfo = this.vipInfo;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("VideoDetailMediaSource(subjectId=");
        stringBuilder.append(string2);
        stringBuilder.append(", se=");
        stringBuilder.append(n8);
        stringBuilder.append(", ep=");
        stringBuilder.append(n9);
        stringBuilder.append(", streams=");
        stringBuilder.append(list2);
        stringBuilder.append(", vipInfo=");
        stringBuilder.append(vipInfo);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

