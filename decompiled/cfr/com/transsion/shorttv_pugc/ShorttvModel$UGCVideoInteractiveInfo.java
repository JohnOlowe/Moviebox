/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ShorttvModel$UGCVideoInteractiveInfo
implements Serializable {
    private String commentNum;
    private String favoriteNum;
    private Boolean hasFavorite;
    private Boolean hasLike;
    private String likeNum;
    private String shareNum;
    private String viewNum;

    public ShorttvModel$UGCVideoInteractiveInfo() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public ShorttvModel$UGCVideoInteractiveInfo(String string2, String string3, String string4, Boolean bl, Boolean bl2, String string5, String string6) {
        this.likeNum = string2;
        this.favoriteNum = string3;
        this.shareNum = string4;
        this.hasLike = bl;
        this.hasFavorite = bl2;
        this.viewNum = string5;
        this.commentNum = string6;
    }

    public /* synthetic */ ShorttvModel$UGCVideoInteractiveInfo(String object, String object2, String string2, Boolean object3, Boolean bl, String object4, String string3, int n8, DefaultConstructorMarker object5) {
        String string4;
        int n9 = n8 & 1;
        if (n9 != 0) {
            n9 = 0;
            object5 = null;
        } else {
            object5 = object;
        }
        int n10 = n8 & 2;
        Object object6 = n10 != 0 ? null : object2;
        n10 = n8 & 4;
        String string5 = n10 != 0 ? null : string2;
        n10 = n8 & 8;
        if (n10 != 0) {
            object3 = Boolean.FALSE;
        }
        Boolean bl2 = object3;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            bl = Boolean.FALSE;
        }
        Boolean bl3 = bl;
        n10 = n8 & 0x20;
        Object object7 = n10 != 0 ? null : object4;
        n10 = n8 & 0x40;
        if (n10 != 0) {
            n8 = 0;
            string4 = null;
        } else {
            string4 = string3;
        }
        object = this;
        object2 = object5;
        string2 = object6;
        object3 = string5;
        bl = bl2;
        object4 = bl3;
        string3 = object7;
        this((String)object5, (String)object6, string5, bl2, bl3, (String)object7, string4);
    }

    public static /* synthetic */ ShorttvModel$UGCVideoInteractiveInfo copy$default(ShorttvModel$UGCVideoInteractiveInfo shorttvModel$UGCVideoInteractiveInfo, String string2, String object, String string3, Boolean object2, Boolean object3, String object4, String object5, int n8, Object object6) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = shorttvModel$UGCVideoInteractiveInfo.likeNum;
        }
        if ((n9 = n8 & 2) != 0) {
            object = shorttvModel$UGCVideoInteractiveInfo.favoriteNum;
        }
        object6 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            string3 = shorttvModel$UGCVideoInteractiveInfo.shareNum;
        }
        String string4 = string3;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = shorttvModel$UGCVideoInteractiveInfo.hasLike;
        }
        Boolean bl = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            object3 = shorttvModel$UGCVideoInteractiveInfo.hasFavorite;
        }
        Boolean bl2 = object3;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            object4 = shorttvModel$UGCVideoInteractiveInfo.viewNum;
        }
        String string5 = object4;
        n10 = n8 & 0x40;
        if (n10 != 0) {
            object5 = shorttvModel$UGCVideoInteractiveInfo.commentNum;
        }
        String string6 = object5;
        object = shorttvModel$UGCVideoInteractiveInfo;
        string3 = string2;
        object2 = object6;
        object3 = string4;
        object4 = bl;
        object5 = bl2;
        object6 = string6;
        return shorttvModel$UGCVideoInteractiveInfo.copy(string2, (String)object2, string4, bl, bl2, string5, string6);
    }

    public final String component1() {
        return this.likeNum;
    }

    public final String component2() {
        return this.favoriteNum;
    }

    public final String component3() {
        return this.shareNum;
    }

    public final Boolean component4() {
        return this.hasLike;
    }

    public final Boolean component5() {
        return this.hasFavorite;
    }

    public final String component6() {
        return this.viewNum;
    }

    public final String component7() {
        return this.commentNum;
    }

    public final ShorttvModel$UGCVideoInteractiveInfo copy(String string2, String string3, String string4, Boolean bl, Boolean bl2, String string5, String string6) {
        ShorttvModel$UGCVideoInteractiveInfo shorttvModel$UGCVideoInteractiveInfo = new ShorttvModel$UGCVideoInteractiveInfo(string2, string3, string4, bl, bl2, string5, string6);
        return shorttvModel$UGCVideoInteractiveInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ShorttvModel$UGCVideoInteractiveInfo;
        if (!bl2) {
            return false;
        }
        object = (ShorttvModel$UGCVideoInteractiveInfo)object;
        Object object2 = this.likeNum;
        Object object3 = ((ShorttvModel$UGCVideoInteractiveInfo)object).likeNum;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.favoriteNum;
        object3 = ((ShorttvModel$UGCVideoInteractiveInfo)object).favoriteNum;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.shareNum;
        object3 = ((ShorttvModel$UGCVideoInteractiveInfo)object).shareNum;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.hasLike;
        object3 = ((ShorttvModel$UGCVideoInteractiveInfo)object).hasLike;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.hasFavorite;
        object3 = ((ShorttvModel$UGCVideoInteractiveInfo)object).hasFavorite;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.viewNum;
        object3 = ((ShorttvModel$UGCVideoInteractiveInfo)object).viewNum;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.commentNum;
        object = ((ShorttvModel$UGCVideoInteractiveInfo)object).commentNum;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getCommentNum() {
        return this.commentNum;
    }

    public final String getFavoriteNum() {
        return this.favoriteNum;
    }

    public final Boolean getHasFavorite() {
        return this.hasFavorite;
    }

    public final Boolean getHasLike() {
        return this.hasLike;
    }

    public final String getLikeNum() {
        return this.likeNum;
    }

    public final String getShareNum() {
        return this.shareNum;
    }

    public final String getViewNum() {
        return this.viewNum;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.likeNum;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.favoriteNum;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.shareNum;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.hasLike;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.hasFavorite;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.viewNum;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.commentNum;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setCommentNum(String string2) {
        this.commentNum = string2;
    }

    public final void setFavoriteNum(String string2) {
        this.favoriteNum = string2;
    }

    public final void setHasFavorite(Boolean bl) {
        this.hasFavorite = bl;
    }

    public final void setHasLike(Boolean bl) {
        this.hasLike = bl;
    }

    public final void setLikeNum(String string2) {
        this.likeNum = string2;
    }

    public final void setShareNum(String string2) {
        this.shareNum = string2;
    }

    public final void setViewNum(String string2) {
        this.viewNum = string2;
    }

    public String toString() {
        String string2 = this.likeNum;
        String string3 = this.favoriteNum;
        String string4 = this.shareNum;
        Boolean bl = this.hasLike;
        Boolean bl2 = this.hasFavorite;
        String string5 = this.viewNum;
        String string6 = this.commentNum;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCVideoInteractiveInfo(likeNum=");
        stringBuilder.append(string2);
        stringBuilder.append(", favoriteNum=");
        stringBuilder.append(string3);
        stringBuilder.append(", shareNum=");
        stringBuilder.append(string4);
        stringBuilder.append(", hasLike=");
        stringBuilder.append(bl);
        stringBuilder.append(", hasFavorite=");
        stringBuilder.append(bl2);
        stringBuilder.append(", viewNum=");
        stringBuilder.append(string5);
        stringBuilder.append(", commentNum=");
        stringBuilder.append(string6);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

