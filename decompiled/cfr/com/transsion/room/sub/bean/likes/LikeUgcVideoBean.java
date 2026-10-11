/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.likes;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.room.sub.bean.likes.LikeUgcVideoBean$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class LikeUgcVideoBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final boolean isAffected;
    private final int likes;

    static {
        LikeUgcVideoBean$a likeUgcVideoBean$a = new LikeUgcVideoBean$a();
        CREATOR = likeUgcVideoBean$a;
    }

    public LikeUgcVideoBean() {
        this(false, 0, 3, null);
    }

    public LikeUgcVideoBean(boolean bl, int n8) {
        this.isAffected = bl;
        this.likes = n8;
    }

    public /* synthetic */ LikeUgcVideoBean(boolean bl, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            bl = false;
        }
        if ((n9 &= 2) != 0) {
            n8 = 0;
        }
        this(bl, n8);
    }

    public static /* synthetic */ LikeUgcVideoBean copy$default(LikeUgcVideoBean likeUgcVideoBean, boolean bl, int n8, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            bl = likeUgcVideoBean.isAffected;
        }
        if ((n9 &= 2) != 0) {
            n8 = likeUgcVideoBean.likes;
        }
        return likeUgcVideoBean.copy(bl, n8);
    }

    public final boolean component1() {
        return this.isAffected;
    }

    public final int component2() {
        return this.likes;
    }

    public final LikeUgcVideoBean copy(boolean bl, int n8) {
        LikeUgcVideoBean likeUgcVideoBean = new LikeUgcVideoBean(bl, n8);
        return likeUgcVideoBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof LikeUgcVideoBean;
        if (n8 == 0) {
            return false;
        }
        object = (LikeUgcVideoBean)object;
        n8 = this.isAffected;
        int n9 = ((LikeUgcVideoBean)object).isAffected;
        if (n8 != n9) {
            return false;
        }
        n8 = this.likes;
        int n10 = ((LikeUgcVideoBean)object).likes;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public final int getLikes() {
        return this.likes;
    }

    public int hashCode() {
        int n8 = e.a(this.isAffected) * 31;
        int n9 = this.likes;
        return n8 + n9;
    }

    public final boolean isAffected() {
        return this.isAffected;
    }

    public String toString() {
        boolean bl = this.isAffected;
        int n8 = this.likes;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LikeUgcVideoBean(isAffected=");
        stringBuilder.append(bl);
        stringBuilder.append(", likes=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        n8 = this.isAffected ? 1 : 0;
        parcel.writeInt(n8);
        n8 = this.likes;
        parcel.writeInt(n8);
    }
}

