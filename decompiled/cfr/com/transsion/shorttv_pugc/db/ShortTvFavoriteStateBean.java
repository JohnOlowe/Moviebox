/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.db;

import androidx.compose.foundation.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvFavoriteStateBean {
    private String favoriteNum;
    private String favoriteTime;
    private boolean hasFavorite;
    private String subjectId;

    public ShortTvFavoriteStateBean() {
        this(null, null, false, null, 15, null);
    }

    public ShortTvFavoriteStateBean(String string2, String string3, boolean bl, String string4) {
        Intrinsics.h(string2, "subjectId");
        this.subjectId = string2;
        this.favoriteNum = string3;
        this.hasFavorite = bl;
        this.favoriteTime = string4;
    }

    public /* synthetic */ ShortTvFavoriteStateBean(String string2, String string3, boolean bl, String string4, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = "";
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = null;
        }
        if ((n9 = n8 & 4) != 0) {
            bl = false;
        }
        if ((n8 &= 8) != 0) {
            string4 = null;
        }
        this(string2, string3, bl, string4);
    }

    public static /* synthetic */ ShortTvFavoriteStateBean copy$default(ShortTvFavoriteStateBean shortTvFavoriteStateBean, String string2, String string3, boolean bl, String string4, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = shortTvFavoriteStateBean.subjectId;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = shortTvFavoriteStateBean.favoriteNum;
        }
        if ((n9 = n8 & 4) != 0) {
            bl = shortTvFavoriteStateBean.hasFavorite;
        }
        if ((n8 &= 8) != 0) {
            string4 = shortTvFavoriteStateBean.favoriteTime;
        }
        return shortTvFavoriteStateBean.copy(string2, string3, bl, string4);
    }

    public final String component1() {
        return this.subjectId;
    }

    public final String component2() {
        return this.favoriteNum;
    }

    public final boolean component3() {
        return this.hasFavorite;
    }

    public final String component4() {
        return this.favoriteTime;
    }

    public final ShortTvFavoriteStateBean copy(String string2, String string3, boolean bl, String string4) {
        Intrinsics.h(string2, "subjectId");
        ShortTvFavoriteStateBean shortTvFavoriteStateBean = new ShortTvFavoriteStateBean(string2, string3, bl, string4);
        return shortTvFavoriteStateBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ShortTvFavoriteStateBean;
        if (!bl2) {
            return false;
        }
        object = (ShortTvFavoriteStateBean)object;
        String string2 = this.subjectId;
        String string3 = ((ShortTvFavoriteStateBean)object).subjectId;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.favoriteNum;
        string3 = ((ShortTvFavoriteStateBean)object).favoriteNum;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        bl2 = this.hasFavorite;
        boolean bl3 = ((ShortTvFavoriteStateBean)object).hasFavorite;
        if (bl2 != bl3) {
            return false;
        }
        string2 = this.favoriteTime;
        object = ((ShortTvFavoriteStateBean)object).favoriteTime;
        boolean bl4 = Intrinsics.c(string2, object);
        if (!bl4) {
            return false;
        }
        return bl;
    }

    public final String getFavoriteNum() {
        return this.favoriteNum;
    }

    public final String getFavoriteTime() {
        return this.favoriteTime;
    }

    public final boolean getHasFavorite() {
        return this.hasFavorite;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public int hashCode() {
        int n8;
        String string2 = this.subjectId;
        int n9 = string2.hashCode() * 31;
        String string3 = this.favoriteNum;
        int n10 = 0;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = e.a(this.hasFavorite);
        n9 = (n9 + n8) * 31;
        string3 = this.favoriteTime;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        return n9 + n10;
    }

    public final void setFavoriteNum(String string2) {
        this.favoriteNum = string2;
    }

    public final void setFavoriteTime(String string2) {
        this.favoriteTime = string2;
    }

    public final void setHasFavorite(boolean bl) {
        this.hasFavorite = bl;
    }

    public final void setSubjectId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.subjectId = string2;
    }

    public String toString() {
        String string2 = this.subjectId;
        String string3 = this.favoriteNum;
        boolean bl = this.hasFavorite;
        String string4 = this.favoriteTime;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ShortTvFavoriteStateBean(subjectId=");
        stringBuilder.append(string2);
        stringBuilder.append(", favoriteNum=");
        stringBuilder.append(string3);
        stringBuilder.append(", hasFavorite=");
        stringBuilder.append(bl);
        stringBuilder.append(", favoriteTime=");
        stringBuilder.append(string4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

