/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.BelongToCollectionTrending$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class BelongToCollectionTrending
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String collectionId;
    private int position;
    private int videoNum;

    static {
        BelongToCollectionTrending$a belongToCollectionTrending$a = new BelongToCollectionTrending$a();
        CREATOR = belongToCollectionTrending$a;
    }

    public BelongToCollectionTrending() {
        this(null, 0, 0, 7, null);
    }

    public BelongToCollectionTrending(String string2, int n8, int n9) {
        this.collectionId = string2;
        this.videoNum = n8;
        this.position = n9;
    }

    public /* synthetic */ BelongToCollectionTrending(String string2, int n8, int n9, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            string2 = null;
        }
        if ((n11 = n10 & 2) != 0) {
            n8 = 0;
        }
        if ((n10 &= 4) != 0) {
            n9 = 0;
        }
        this(string2, n8, n9);
    }

    public static /* synthetic */ BelongToCollectionTrending copy$default(BelongToCollectionTrending belongToCollectionTrending, String string2, int n8, int n9, int n10, Object object) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            string2 = belongToCollectionTrending.collectionId;
        }
        if ((n11 = n10 & 2) != 0) {
            n8 = belongToCollectionTrending.videoNum;
        }
        if ((n10 &= 4) != 0) {
            n9 = belongToCollectionTrending.position;
        }
        return belongToCollectionTrending.copy(string2, n8, n9);
    }

    public final String component1() {
        return this.collectionId;
    }

    public final int component2() {
        return this.videoNum;
    }

    public final int component3() {
        return this.position;
    }

    public final BelongToCollectionTrending copy(String string2, int n8, int n9) {
        BelongToCollectionTrending belongToCollectionTrending = new BelongToCollectionTrending(string2, n8, n9);
        return belongToCollectionTrending;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof BelongToCollectionTrending;
        if (n8 == 0) {
            return false;
        }
        object = (BelongToCollectionTrending)object;
        String string2 = this.collectionId;
        String string3 = ((BelongToCollectionTrending)object).collectionId;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.videoNum;
        int n9 = ((BelongToCollectionTrending)object).videoNum;
        if (n8 != n9) {
            return false;
        }
        n8 = this.position;
        int n10 = ((BelongToCollectionTrending)object).position;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public final String getCollectionId() {
        return this.collectionId;
    }

    public final int getPosition() {
        return this.position;
    }

    public final int getVideoNum() {
        return this.videoNum;
    }

    public int hashCode() {
        int n8;
        String string2 = this.collectionId;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n8 *= 31;
        int n9 = this.videoNum;
        n8 = (n8 + n9) * 31;
        n9 = this.position;
        return n8 + n9;
    }

    public final void setCollectionId(String string2) {
        this.collectionId = string2;
    }

    public final void setPosition(int n8) {
        this.position = n8;
    }

    public final void setVideoNum(int n8) {
        this.videoNum = n8;
    }

    public String toString() {
        String string2 = this.collectionId;
        int n8 = this.videoNum;
        int n9 = this.position;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BelongToCollectionTrending(collectionId=");
        stringBuilder.append(string2);
        stringBuilder.append(", videoNum=");
        stringBuilder.append(n8);
        stringBuilder.append(", position=");
        stringBuilder.append(n9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.collectionId;
        parcel.writeString(string2);
        n8 = this.videoNum;
        parcel.writeInt(n8);
        n8 = this.position;
        parcel.writeInt(n8);
    }
}

