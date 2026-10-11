/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.room.sub.bean.subscription.CreatorTrending$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class CreatorTrending
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String avatar;
    private boolean hasSubscribe;
    private String nickname;
    private String uid;

    static {
        CreatorTrending$a creatorTrending$a = new CreatorTrending$a();
        CREATOR = creatorTrending$a;
    }

    public CreatorTrending() {
        this(null, null, null, false, 15, null);
    }

    public CreatorTrending(String string2, String string3, String string4, boolean bl) {
        this.uid = string2;
        this.nickname = string3;
        this.avatar = string4;
        this.hasSubscribe = bl;
    }

    public /* synthetic */ CreatorTrending(String string2, String string3, String string4, boolean bl, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = null;
        }
        if ((n9 = n8 & 4) != 0) {
            string4 = null;
        }
        if ((n8 &= 8) != 0) {
            bl = false;
        }
        this(string2, string3, string4, bl);
    }

    public static /* synthetic */ CreatorTrending copy$default(CreatorTrending creatorTrending, String string2, String string3, String string4, boolean bl, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = creatorTrending.uid;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = creatorTrending.nickname;
        }
        if ((n9 = n8 & 4) != 0) {
            string4 = creatorTrending.avatar;
        }
        if ((n8 &= 8) != 0) {
            bl = creatorTrending.hasSubscribe;
        }
        return creatorTrending.copy(string2, string3, string4, bl);
    }

    public final String component1() {
        return this.uid;
    }

    public final String component2() {
        return this.nickname;
    }

    public final String component3() {
        return this.avatar;
    }

    public final boolean component4() {
        return this.hasSubscribe;
    }

    public final CreatorTrending copy(String string2, String string3, String string4, boolean bl) {
        CreatorTrending creatorTrending = new CreatorTrending(string2, string3, string4, bl);
        return creatorTrending;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof CreatorTrending;
        if (!bl2) {
            return false;
        }
        object = (CreatorTrending)object;
        String string2 = this.uid;
        String string3 = ((CreatorTrending)object).uid;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.nickname;
        string3 = ((CreatorTrending)object).nickname;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.avatar;
        string3 = ((CreatorTrending)object).avatar;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        bl2 = this.hasSubscribe;
        boolean bl3 = ((CreatorTrending)object).hasSubscribe;
        if (bl2 != bl3) {
            return false;
        }
        return bl;
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final boolean getHasSubscribe() {
        return this.hasSubscribe;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getUid() {
        return this.uid;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.uid;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        String string3 = this.nickname;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.avatar;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        n9 = (n9 + n10) * 31;
        n10 = e.a(this.hasSubscribe);
        return n9 + n10;
    }

    public final void setAvatar(String string2) {
        this.avatar = string2;
    }

    public final void setHasSubscribe(boolean bl) {
        this.hasSubscribe = bl;
    }

    public final void setNickname(String string2) {
        this.nickname = string2;
    }

    public final void setUid(String string2) {
        this.uid = string2;
    }

    public String toString() {
        String string2 = this.uid;
        String string3 = this.nickname;
        String string4 = this.avatar;
        boolean bl = this.hasSubscribe;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CreatorTrending(uid=");
        stringBuilder.append(string2);
        stringBuilder.append(", nickname=");
        stringBuilder.append(string3);
        stringBuilder.append(", avatar=");
        stringBuilder.append(string4);
        stringBuilder.append(", hasSubscribe=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.uid;
        parcel.writeString(string2);
        string2 = this.nickname;
        parcel.writeString(string2);
        string2 = this.avatar;
        parcel.writeString(string2);
        n8 = this.hasSubscribe ? 1 : 0;
        parcel.writeInt(n8);
    }
}

