/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class VideoBean {
    private Long playProgress;
    private final String postId;
    private String url;

    public VideoBean(String string2, Long l8, String string3) {
        Intrinsics.h(string2, "postId");
        this.postId = string2;
        this.playProgress = l8;
        this.url = string3;
    }

    public /* synthetic */ VideoBean(String string2, Long l8, String string3, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 2;
        if (n9 != 0) {
            l8 = null;
        }
        if ((n8 &= 4) != 0) {
            string3 = null;
        }
        this(string2, l8, string3);
    }

    public static /* synthetic */ VideoBean copy$default(VideoBean videoBean, String string2, Long l8, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = videoBean.postId;
        }
        if ((n9 = n8 & 2) != 0) {
            l8 = videoBean.playProgress;
        }
        if ((n8 &= 4) != 0) {
            string3 = videoBean.url;
        }
        return videoBean.copy(string2, l8, string3);
    }

    public final String component1() {
        return this.postId;
    }

    public final Long component2() {
        return this.playProgress;
    }

    public final String component3() {
        return this.url;
    }

    public final VideoBean copy(String string2, Long l8, String string3) {
        Intrinsics.h(string2, "postId");
        VideoBean videoBean = new VideoBean(string2, l8, string3);
        return videoBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof VideoBean;
        if (!bl2) {
            return false;
        }
        object = (VideoBean)object;
        Object object2 = this.postId;
        Object object3 = ((VideoBean)object).postId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.playProgress;
        object3 = ((VideoBean)object).playProgress;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.url;
        object = ((VideoBean)object).url;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Long getPlayProgress() {
        return this.playProgress;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int n8;
        String string2 = this.postId;
        int n9 = string2.hashCode() * 31;
        Object object = this.playProgress;
        int n10 = 0;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.url;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setPlayProgress(Long l8) {
        this.playProgress = l8;
    }

    public final void setUrl(String string2) {
        this.url = string2;
    }

    public String toString() {
        String string2 = this.postId;
        Long l8 = this.playProgress;
        String string3 = this.url;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("VideoBean(postId=");
        stringBuilder.append(string2);
        stringBuilder.append(", playProgress=");
        stringBuilder.append(l8);
        stringBuilder.append(", url=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

