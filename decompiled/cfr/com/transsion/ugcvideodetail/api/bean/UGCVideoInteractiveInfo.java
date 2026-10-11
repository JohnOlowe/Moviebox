/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.api.bean;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UGCVideoInteractiveInfo
implements Serializable {
    private String commentNum;
    private String favoriteNum;
    private Boolean hasFavorite;
    private Boolean hasLike;
    private String likeNum;
    private String shareNum;

    public UGCVideoInteractiveInfo() {
        this(null, null, null, null, null, null, 63, null);
    }

    public UGCVideoInteractiveInfo(String string2, String string3, String string4, Boolean bl, Boolean bl2, String string5) {
        this.likeNum = string2;
        this.favoriteNum = string3;
        this.shareNum = string4;
        this.hasLike = bl;
        this.hasFavorite = bl2;
        this.commentNum = string5;
    }

    public /* synthetic */ UGCVideoInteractiveInfo(String object, String object2, String string2, Boolean object3, Boolean bl, String object4, int n8, DefaultConstructorMarker object5) {
        String string3;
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
        String string4 = n10 != 0 ? null : string2;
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
        if (n10 != 0) {
            n8 = 0;
            string3 = null;
        } else {
            string3 = object4;
        }
        object = this;
        object2 = object5;
        string2 = object6;
        object3 = string4;
        bl = bl2;
        object4 = bl3;
        this((String)object5, (String)object6, string4, bl2, bl3, string3);
    }

    public static /* synthetic */ UGCVideoInteractiveInfo copy$default(UGCVideoInteractiveInfo uGCVideoInteractiveInfo, String string2, String object, String string3, Boolean object2, Boolean object3, String object4, int n8, Object object5) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = uGCVideoInteractiveInfo.likeNum;
        }
        if ((n9 = n8 & 2) != 0) {
            object = uGCVideoInteractiveInfo.favoriteNum;
        }
        object5 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            string3 = uGCVideoInteractiveInfo.shareNum;
        }
        String string4 = string3;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = uGCVideoInteractiveInfo.hasLike;
        }
        Boolean bl = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            object3 = uGCVideoInteractiveInfo.hasFavorite;
        }
        Boolean bl2 = object3;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            object4 = uGCVideoInteractiveInfo.commentNum;
        }
        String string5 = object4;
        object = uGCVideoInteractiveInfo;
        string3 = string2;
        object2 = object5;
        object3 = string4;
        object4 = bl;
        object5 = string5;
        return uGCVideoInteractiveInfo.copy(string2, (String)object2, string4, bl, bl2, string5);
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
        return this.commentNum;
    }

    public final UGCVideoInteractiveInfo copy(String string2, String string3, String string4, Boolean bl, Boolean bl2, String string5) {
        UGCVideoInteractiveInfo uGCVideoInteractiveInfo = new UGCVideoInteractiveInfo(string2, string3, string4, bl, bl2, string5);
        return uGCVideoInteractiveInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UGCVideoInteractiveInfo;
        if (!bl2) {
            return false;
        }
        object = (UGCVideoInteractiveInfo)object;
        Object object2 = this.likeNum;
        Object object3 = ((UGCVideoInteractiveInfo)object).likeNum;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.favoriteNum;
        object3 = ((UGCVideoInteractiveInfo)object).favoriteNum;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.shareNum;
        object3 = ((UGCVideoInteractiveInfo)object).shareNum;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.hasLike;
        object3 = ((UGCVideoInteractiveInfo)object).hasLike;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.hasFavorite;
        object3 = ((UGCVideoInteractiveInfo)object).hasFavorite;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.commentNum;
        object = ((UGCVideoInteractiveInfo)object).commentNum;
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

    public String toString() {
        String string2 = this.likeNum;
        String string3 = this.favoriteNum;
        String string4 = this.shareNum;
        Boolean bl = this.hasLike;
        Boolean bl2 = this.hasFavorite;
        String string5 = this.commentNum;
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
        stringBuilder.append(", commentNum=");
        stringBuilder.append(string5);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

