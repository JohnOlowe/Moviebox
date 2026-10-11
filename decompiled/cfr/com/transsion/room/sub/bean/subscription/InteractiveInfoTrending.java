/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.room.sub.bean.subscription.InteractiveInfoTrending$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class InteractiveInfoTrending
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String commentNum;
    private String favoriteNum;
    private boolean hasFavorite;
    private boolean hasLike;
    private String likeNum;
    private String shareNum;
    private String viewNum;

    static {
        InteractiveInfoTrending$a interactiveInfoTrending$a = new InteractiveInfoTrending$a();
        CREATOR = interactiveInfoTrending$a;
    }

    public InteractiveInfoTrending() {
        this(null, false, null, false, null, null, null, 127, null);
    }

    public InteractiveInfoTrending(String string2, boolean bl, String string3, boolean bl2, String string4, String string5, String string6) {
        this.likeNum = string2;
        this.hasLike = bl;
        this.favoriteNum = string3;
        this.hasFavorite = bl2;
        this.shareNum = string4;
        this.viewNum = string5;
        this.commentNum = string6;
    }

    public /* synthetic */ InteractiveInfoTrending(String object, boolean bl, String string2, boolean bl2, String string3, String string4, String string5, int n8, DefaultConstructorMarker object2) {
        String string6;
        int n9 = n8 & 1;
        if (n9 != 0) {
            n9 = 0;
            object2 = null;
        } else {
            object2 = object;
        }
        int n10 = n8 & 2;
        boolean bl3 = false;
        boolean bl4 = n10 != 0 ? false : bl;
        n10 = n8 & 4;
        String string7 = n10 != 0 ? null : string2;
        n10 = n8 & 8;
        if (n10 == 0) {
            bl3 = bl2;
        }
        n10 = n8 & 0x10;
        String string8 = n10 != 0 ? null : string3;
        n10 = n8 & 0x20;
        String string9 = n10 != 0 ? null : string4;
        n10 = n8 & 0x40;
        if (n10 != 0) {
            n8 = 0;
            string6 = null;
        } else {
            string6 = string5;
        }
        object = this;
        string4 = string8;
        string5 = string9;
        this((String)object2, bl4, string7, bl3, string8, string9, string6);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ InteractiveInfoTrending copy$default(InteractiveInfoTrending interactiveInfoTrending, String string2, boolean bl, String string3, boolean bl2, String string4, String string5, String string6, int n8, Object object) {
        String string7;
        String string8;
        String string9;
        boolean bl3;
        String string10;
        boolean bl4;
        void var8_16;
        int n9 = var8_16 & 1;
        if (n9) {
            string2 = interactiveInfoTrending.likeNum;
        }
        if (n9 = var8_16 & 2) {
            bl4 = interactiveInfoTrending.hasLike;
        }
        n9 = bl4;
        int n10 = var8_16 & 4;
        if (n10 != 0) {
            string10 = interactiveInfoTrending.favoriteNum;
        }
        void var11_19 = string10;
        int n11 = var8_16 & 8;
        if (n11 != 0) {
            bl3 = interactiveInfoTrending.hasFavorite;
        }
        void var12_20 = bl3;
        int n12 = var8_16 & 0x10;
        if (n12 != 0) {
            string9 = interactiveInfoTrending.shareNum;
        }
        void var13_21 = string9;
        int n13 = var8_16 & 0x20;
        if (n13 != 0) {
            string8 = interactiveInfoTrending.viewNum;
        }
        void var14_22 = string8;
        int n14 = var8_16 & 0x40;
        if (n14 != 0) {
            string7 = interactiveInfoTrending.commentNum;
        }
        void var15_23 = string7;
        string10 = string2;
        int n15 = n9;
        string9 = var11_19;
        string7 = var13_21;
        return interactiveInfoTrending.copy(string2, n9 != 0, (String)var11_19, (boolean)var12_20, (String)var13_21, (String)var14_22, (String)var15_23);
    }

    public final String component1() {
        return this.likeNum;
    }

    public final boolean component2() {
        return this.hasLike;
    }

    public final String component3() {
        return this.favoriteNum;
    }

    public final boolean component4() {
        return this.hasFavorite;
    }

    public final String component5() {
        return this.shareNum;
    }

    public final String component6() {
        return this.viewNum;
    }

    public final String component7() {
        return this.commentNum;
    }

    public final InteractiveInfoTrending copy(String string2, boolean bl, String string3, boolean bl2, String string4, String string5, String string6) {
        InteractiveInfoTrending interactiveInfoTrending = new InteractiveInfoTrending(string2, bl, string3, bl2, string4, string5, string6);
        return interactiveInfoTrending;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof InteractiveInfoTrending;
        if (!bl2) {
            return false;
        }
        object = (InteractiveInfoTrending)object;
        String string2 = this.likeNum;
        String string3 = ((InteractiveInfoTrending)object).likeNum;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        bl2 = this.hasLike;
        boolean bl3 = ((InteractiveInfoTrending)object).hasLike;
        if (bl2 != bl3) {
            return false;
        }
        string2 = this.favoriteNum;
        string3 = ((InteractiveInfoTrending)object).favoriteNum;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        bl2 = this.hasFavorite;
        bl3 = ((InteractiveInfoTrending)object).hasFavorite;
        if (bl2 != bl3) {
            return false;
        }
        string2 = this.shareNum;
        string3 = ((InteractiveInfoTrending)object).shareNum;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.viewNum;
        string3 = ((InteractiveInfoTrending)object).viewNum;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.commentNum;
        object = ((InteractiveInfoTrending)object).commentNum;
        boolean bl4 = Intrinsics.c(string2, object);
        if (!bl4) {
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

    public final boolean getHasFavorite() {
        return this.hasFavorite;
    }

    public final boolean getHasLike() {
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
        String string2 = this.likeNum;
        int n9 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n8 *= 31;
        int n10 = e.a(this.hasLike);
        n8 = (n8 + n10) * 31;
        String string3 = this.favoriteNum;
        if (string3 == null) {
            n10 = 0;
            string3 = null;
        } else {
            n10 = string3.hashCode();
        }
        n8 = (n8 + n10) * 31;
        n10 = e.a(this.hasFavorite);
        n8 = (n8 + n10) * 31;
        string3 = this.shareNum;
        if (string3 == null) {
            n10 = 0;
            string3 = null;
        } else {
            n10 = string3.hashCode();
        }
        n8 = (n8 + n10) * 31;
        string3 = this.viewNum;
        if (string3 == null) {
            n10 = 0;
            string3 = null;
        } else {
            n10 = string3.hashCode();
        }
        n8 = (n8 + n10) * 31;
        string3 = this.commentNum;
        if (string3 != null) {
            n9 = string3.hashCode();
        }
        return n8 + n9;
    }

    public final void setCommentNum(String string2) {
        this.commentNum = string2;
    }

    public final void setFavoriteNum(String string2) {
        this.favoriteNum = string2;
    }

    public final void setHasFavorite(boolean bl) {
        this.hasFavorite = bl;
    }

    public final void setHasLike(boolean bl) {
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
        boolean bl = this.hasLike;
        String string3 = this.favoriteNum;
        boolean bl2 = this.hasFavorite;
        String string4 = this.shareNum;
        String string5 = this.viewNum;
        String string6 = this.commentNum;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("InteractiveInfoTrending(likeNum=");
        stringBuilder.append(string2);
        stringBuilder.append(", hasLike=");
        stringBuilder.append(bl);
        stringBuilder.append(", favoriteNum=");
        stringBuilder.append(string3);
        stringBuilder.append(", hasFavorite=");
        stringBuilder.append(bl2);
        stringBuilder.append(", shareNum=");
        stringBuilder.append(string4);
        stringBuilder.append(", viewNum=");
        stringBuilder.append(string5);
        stringBuilder.append(", commentNum=");
        stringBuilder.append(string6);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.likeNum;
        parcel.writeString(string2);
        n8 = this.hasLike ? 1 : 0;
        parcel.writeInt(n8);
        string2 = this.favoriteNum;
        parcel.writeString(string2);
        n8 = this.hasFavorite ? 1 : 0;
        parcel.writeInt(n8);
        string2 = this.shareNum;
        parcel.writeString(string2);
        string2 = this.viewNum;
        parcel.writeString(string2);
        string2 = this.commentNum;
        parcel.writeString(string2);
    }
}

