/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.bean;

import androidx.compose.foundation.e;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import uy.c;

public final class ShortTVFavInfo
implements Serializable {
    private String favoriteNum;
    private String favoriteTime;
    private boolean hasFavorite;

    public ShortTVFavInfo() {
        this(null, false, null, 7, null);
    }

    public ShortTVFavInfo(String string2, boolean bl, String string3) {
        this.favoriteNum = string2;
        this.hasFavorite = bl;
        this.favoriteTime = string3;
    }

    public /* synthetic */ ShortTVFavInfo(String string2, boolean bl, String string3, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n9 = n8 & 2) != 0) {
            bl = false;
        }
        if ((n8 &= 4) != 0) {
            string3 = null;
        }
        this(string2, bl, string3);
    }

    public static /* synthetic */ ShortTVFavInfo copy$default(ShortTVFavInfo shortTVFavInfo, String string2, boolean bl, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = shortTVFavInfo.favoriteNum;
        }
        if ((n9 = n8 & 2) != 0) {
            bl = shortTVFavInfo.hasFavorite;
        }
        if ((n8 &= 4) != 0) {
            string3 = shortTVFavInfo.favoriteTime;
        }
        return shortTVFavInfo.copy(string2, bl, string3);
    }

    public final String component1() {
        return this.favoriteNum;
    }

    public final boolean component2() {
        return this.hasFavorite;
    }

    public final String component3() {
        return this.favoriteTime;
    }

    public final ShortTVFavInfo copy(String string2, boolean bl, String string3) {
        ShortTVFavInfo shortTVFavInfo = new ShortTVFavInfo(string2, bl, string3);
        return shortTVFavInfo;
    }

    public boolean equals(Object object) {
        boolean bl;
        Object object2;
        boolean bl2 = true;
        if (this == object) {
            return bl2;
        }
        if (object != null) {
            object2 = object.getClass();
        } else {
            bl = false;
            object2 = null;
        }
        bl = Intrinsics.c(ShortTVFavInfo.class, object2);
        if (!bl) {
            return false;
        }
        Intrinsics.f(object, "null cannot be cast to non-null type com.transsion.shorttv.bean.ShortTVFavInfo");
        object = (ShortTVFavInfo)object;
        object2 = this.favoriteNum;
        String string2 = ((ShortTVFavInfo)object).favoriteNum;
        bl = Intrinsics.c(object2, string2);
        if (!bl) {
            return false;
        }
        bl = this.hasFavorite;
        boolean bl3 = ((ShortTVFavInfo)object).hasFavorite;
        if (bl != bl3) {
            return false;
        }
        object2 = this.favoriteTime;
        object = ((ShortTVFavInfo)object).favoriteTime;
        boolean bl4 = Intrinsics.c(object2, object);
        if (!bl4) {
            return false;
        }
        return bl2;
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

    public int hashCode() {
        int n8;
        String string2 = this.favoriteNum;
        int n9 = 0;
        if (string2 != null) {
            n8 = string2.hashCode();
        } else {
            n8 = 0;
            string2 = null;
        }
        n8 *= 31;
        int n10 = e.a(this.hasFavorite);
        n8 = (n8 + n10) * 31;
        String string3 = this.favoriteTime;
        if (string3 != null) {
            n9 = string3.hashCode();
        }
        return n8 + n9;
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

    public String toString() {
        String string2 = this.favoriteNum;
        boolean bl = this.hasFavorite;
        String string3 = this.favoriteTime;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ShortTVFavInfo(favoriteNum=");
        stringBuilder.append(string2);
        stringBuilder.append(", hasFavorite=");
        stringBuilder.append(bl);
        stringBuilder.append(", favoriteTime=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void update(c c9) {
        boolean bl;
        int n8;
        String string2;
        block10: {
            String string3;
            block9: {
                if (c9 == null) {
                    return;
                }
                string2 = c9.b();
                try {
                    string3 = this.favoriteNum;
                    if (string3 == null) break block9;
                }
                catch (Exception exception) {}
                n8 = Integer.parseInt(string3);
                break block10;
            }
            n8 = 0;
            string3 = null;
        }
        if (string2 == null) {
            int n9 = c9.a();
            if (n9 != 0 && (n9 = this.hasFavorite) == 0) {
                string2 = String.valueOf(++n8);
            } else {
                n9 = c9.a();
                if (n9 == 0 && (n9 = this.hasFavorite) != 0) {
                    n9 = Math.max(0, n8 += -1);
                    string2 = String.valueOf(n9);
                } else {
                    string2 = this.favoriteNum;
                }
            }
        }
        this.favoriteNum = string2;
        this.hasFavorite = bl = c9.a();
    }
}

