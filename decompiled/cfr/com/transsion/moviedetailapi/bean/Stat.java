/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class Stat
implements Serializable {
    private Long commentCount;
    private Long likeCount;
    private Long mediaViewCount;
    private Long shareCount;
    private Long viewCount;

    public Stat(Long l8, Long l9, Long l10, Long l11, Long l12) {
        this.commentCount = l8;
        this.likeCount = l9;
        this.mediaViewCount = l10;
        this.shareCount = l11;
        this.viewCount = l12;
    }

    public static /* synthetic */ Stat copy$default(Stat stat, Long l8, Long serializable, Long l9, Long object, Long l10, int n8, Object object2) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            l8 = stat.commentCount;
        }
        if ((n9 = n8 & 2) != 0) {
            serializable = stat.likeCount;
        }
        object2 = serializable;
        int n10 = n8 & 4;
        if (n10 != 0) {
            l9 = stat.mediaViewCount;
        }
        Long l11 = l9;
        n10 = n8 & 8;
        if (n10 != 0) {
            object = stat.shareCount;
        }
        Long l12 = object;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            l10 = stat.viewCount;
        }
        Long l13 = l10;
        serializable = stat;
        l9 = l8;
        object = object2;
        l10 = l11;
        object2 = l13;
        return stat.copy(l8, (Long)object, l11, l12, l13);
    }

    public final Long component1() {
        return this.commentCount;
    }

    public final Long component2() {
        return this.likeCount;
    }

    public final Long component3() {
        return this.mediaViewCount;
    }

    public final Long component4() {
        return this.shareCount;
    }

    public final Long component5() {
        return this.viewCount;
    }

    public final Stat copy(Long l8, Long l9, Long l10, Long l11, Long l12) {
        Stat stat = new Stat(l8, l9, l10, l11, l12);
        return stat;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof Stat;
        if (!bl2) {
            return false;
        }
        object = (Stat)object;
        Long l8 = this.commentCount;
        Long l9 = ((Stat)object).commentCount;
        bl2 = Intrinsics.c(l8, l9);
        if (!bl2) {
            return false;
        }
        l8 = this.likeCount;
        l9 = ((Stat)object).likeCount;
        bl2 = Intrinsics.c(l8, l9);
        if (!bl2) {
            return false;
        }
        l8 = this.mediaViewCount;
        l9 = ((Stat)object).mediaViewCount;
        bl2 = Intrinsics.c(l8, l9);
        if (!bl2) {
            return false;
        }
        l8 = this.shareCount;
        l9 = ((Stat)object).shareCount;
        bl2 = Intrinsics.c(l8, l9);
        if (!bl2) {
            return false;
        }
        l8 = this.viewCount;
        object = ((Stat)object).viewCount;
        boolean bl3 = Intrinsics.c(l8, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Long getCommentCount() {
        return this.commentCount;
    }

    public final Long getLikeCount() {
        return this.likeCount;
    }

    public final Long getMediaViewCount() {
        return this.mediaViewCount;
    }

    public final Long getShareCount() {
        return this.shareCount;
    }

    public final Long getViewCount() {
        return this.viewCount;
    }

    public int hashCode() {
        int n8;
        int n9;
        Long l8 = this.commentCount;
        int n10 = 0;
        if (l8 == null) {
            n9 = 0;
            l8 = null;
        } else {
            n9 = ((Object)l8).hashCode();
        }
        n9 *= 31;
        Long l9 = this.likeCount;
        if (l9 == null) {
            n8 = 0;
            l9 = null;
        } else {
            n8 = ((Object)l9).hashCode();
        }
        n9 = (n9 + n8) * 31;
        l9 = this.mediaViewCount;
        if (l9 == null) {
            n8 = 0;
            l9 = null;
        } else {
            n8 = ((Object)l9).hashCode();
        }
        n9 = (n9 + n8) * 31;
        l9 = this.shareCount;
        if (l9 == null) {
            n8 = 0;
            l9 = null;
        } else {
            n8 = ((Object)l9).hashCode();
        }
        n9 = (n9 + n8) * 31;
        l9 = this.viewCount;
        if (l9 != null) {
            n10 = ((Object)l9).hashCode();
        }
        return n9 + n10;
    }

    public final void setCommentCount(Long l8) {
        this.commentCount = l8;
    }

    public final void setLikeCount(Long l8) {
        this.likeCount = l8;
    }

    public final void setMediaViewCount(Long l8) {
        this.mediaViewCount = l8;
    }

    public final void setShareCount(Long l8) {
        this.shareCount = l8;
    }

    public final void setViewCount(Long l8) {
        this.viewCount = l8;
    }

    public String toString() {
        Long l8 = this.commentCount;
        Long l9 = this.likeCount;
        Long l10 = this.mediaViewCount;
        Long l11 = this.shareCount;
        Long l12 = this.viewCount;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Stat(commentCount=");
        stringBuilder.append(l8);
        stringBuilder.append(", likeCount=");
        stringBuilder.append(l9);
        stringBuilder.append(", mediaViewCount=");
        stringBuilder.append(l10);
        stringBuilder.append(", shareCount=");
        stringBuilder.append(l11);
        stringBuilder.append(", viewCount=");
        stringBuilder.append(l12);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

