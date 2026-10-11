/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class GifBean
implements Serializable {
    private String firstFrameUrl;
    private String videoUrl;

    public GifBean(String string2, String string3) {
        this.firstFrameUrl = string2;
        this.videoUrl = string3;
    }

    public static /* synthetic */ GifBean copy$default(GifBean gifBean, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = gifBean.firstFrameUrl;
        }
        if ((n8 &= 2) != 0) {
            string3 = gifBean.videoUrl;
        }
        return gifBean.copy(string2, string3);
    }

    public final String component1() {
        return this.firstFrameUrl;
    }

    public final String component2() {
        return this.videoUrl;
    }

    public final GifBean copy(String string2, String string3) {
        GifBean gifBean = new GifBean(string2, string3);
        return gifBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof GifBean;
        if (!bl2) {
            return false;
        }
        object = (GifBean)object;
        String string2 = this.firstFrameUrl;
        String string3 = ((GifBean)object).firstFrameUrl;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.videoUrl;
        object = ((GifBean)object).videoUrl;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getFirstFrameUrl() {
        return this.firstFrameUrl;
    }

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public int hashCode() {
        int n8;
        String string2 = this.firstFrameUrl;
        int n9 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n8 *= 31;
        String string3 = this.videoUrl;
        if (string3 != null) {
            n9 = string3.hashCode();
        }
        return n8 + n9;
    }

    public final void setFirstFrameUrl(String string2) {
        this.firstFrameUrl = string2;
    }

    public final void setVideoUrl(String string2) {
        this.videoUrl = string2;
    }

    public String toString() {
        String string2 = this.firstFrameUrl;
        String string3 = this.videoUrl;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("GifBean(firstFrameUrl=");
        stringBuilder.append(string2);
        stringBuilder.append(", videoUrl=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

