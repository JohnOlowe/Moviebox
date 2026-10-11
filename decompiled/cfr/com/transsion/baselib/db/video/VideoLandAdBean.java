/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class VideoLandAdBean {
    private int endAdDayKey;
    private String resourceId;
    private int startAdDayKey;

    public VideoLandAdBean(String string2, int n8, int n9) {
        Intrinsics.h(string2, "resourceId");
        this.resourceId = string2;
        this.startAdDayKey = n8;
        this.endAdDayKey = n9;
    }

    public /* synthetic */ VideoLandAdBean(String string2, int n8, int n9, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        int n11 = n10 & 2;
        if (n11 != 0) {
            n8 = 0;
        }
        if ((n10 &= 4) != 0) {
            n9 = 0;
        }
        this(string2, n8, n9);
    }

    public static /* synthetic */ VideoLandAdBean copy$default(VideoLandAdBean videoLandAdBean, String string2, int n8, int n9, int n10, Object object) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            string2 = videoLandAdBean.resourceId;
        }
        if ((n11 = n10 & 2) != 0) {
            n8 = videoLandAdBean.startAdDayKey;
        }
        if ((n10 &= 4) != 0) {
            n9 = videoLandAdBean.endAdDayKey;
        }
        return videoLandAdBean.copy(string2, n8, n9);
    }

    public final String component1() {
        return this.resourceId;
    }

    public final int component2() {
        return this.startAdDayKey;
    }

    public final int component3() {
        return this.endAdDayKey;
    }

    public final VideoLandAdBean copy(String string2, int n8, int n9) {
        Intrinsics.h(string2, "resourceId");
        VideoLandAdBean videoLandAdBean = new VideoLandAdBean(string2, n8, n9);
        return videoLandAdBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof VideoLandAdBean;
        if (n8 == 0) {
            return false;
        }
        object = (VideoLandAdBean)object;
        String string2 = this.resourceId;
        String string3 = ((VideoLandAdBean)object).resourceId;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.startAdDayKey;
        int n9 = ((VideoLandAdBean)object).startAdDayKey;
        if (n8 != n9) {
            return false;
        }
        n8 = this.endAdDayKey;
        int n10 = ((VideoLandAdBean)object).endAdDayKey;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public final int getEndAdDayKey() {
        return this.endAdDayKey;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final int getStartAdDayKey() {
        return this.startAdDayKey;
    }

    public int hashCode() {
        int n8 = this.resourceId.hashCode() * 31;
        int n9 = this.startAdDayKey;
        n8 = (n8 + n9) * 31;
        n9 = this.endAdDayKey;
        return n8 + n9;
    }

    public final void setEndAdDayKey(int n8) {
        this.endAdDayKey = n8;
    }

    public final void setResourceId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.resourceId = string2;
    }

    public final void setStartAdDayKey(int n8) {
        this.startAdDayKey = n8;
    }

    public String toString() {
        String string2 = this.resourceId;
        int n8 = this.startAdDayKey;
        int n9 = this.endAdDayKey;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("VideoLandAdBean(resourceId=");
        stringBuilder.append(string2);
        stringBuilder.append(", startAdDayKey=");
        stringBuilder.append(n8);
        stringBuilder.append(", endAdDayKey=");
        stringBuilder.append(n9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

