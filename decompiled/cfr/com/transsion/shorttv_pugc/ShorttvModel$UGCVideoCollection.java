/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideoCollection$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ShorttvModel$UGCVideoCollection
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String collectionId;
    private String collectionName;
    private Integer position;
    private Integer videoNum;

    static {
        ShorttvModel$UGCVideoCollection$a shorttvModel$UGCVideoCollection$a = new ShorttvModel$UGCVideoCollection$a();
        CREATOR = shorttvModel$UGCVideoCollection$a;
    }

    public ShorttvModel$UGCVideoCollection() {
        this(null, null, null, null, 15, null);
    }

    public ShorttvModel$UGCVideoCollection(String string2, Integer n8, Integer n9, String string3) {
        this.collectionId = string2;
        this.videoNum = n8;
        this.position = n9;
        this.collectionName = string3;
    }

    public /* synthetic */ ShorttvModel$UGCVideoCollection(String string2, Integer n8, Integer n9, String string3, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            string2 = null;
        }
        if ((n11 = n10 & 2) != 0) {
            n8 = 0;
        }
        if ((n11 = n10 & 4) != 0) {
            n9 = 0;
        }
        if ((n10 &= 8) != 0) {
            string3 = null;
        }
        this(string2, n8, n9, string3);
    }

    public static /* synthetic */ ShorttvModel$UGCVideoCollection copy$default(ShorttvModel$UGCVideoCollection shorttvModel$UGCVideoCollection, String string2, Integer n8, Integer n9, String string3, int n10, Object object) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            string2 = shorttvModel$UGCVideoCollection.collectionId;
        }
        if ((n11 = n10 & 2) != 0) {
            n8 = shorttvModel$UGCVideoCollection.videoNum;
        }
        if ((n11 = n10 & 4) != 0) {
            n9 = shorttvModel$UGCVideoCollection.position;
        }
        if ((n10 &= 8) != 0) {
            string3 = shorttvModel$UGCVideoCollection.collectionName;
        }
        return shorttvModel$UGCVideoCollection.copy(string2, n8, n9, string3);
    }

    public final String component1() {
        return this.collectionId;
    }

    public final Integer component2() {
        return this.videoNum;
    }

    public final Integer component3() {
        return this.position;
    }

    public final String component4() {
        return this.collectionName;
    }

    public final ShorttvModel$UGCVideoCollection copy(String string2, Integer n8, Integer n9, String string3) {
        ShorttvModel$UGCVideoCollection shorttvModel$UGCVideoCollection = new ShorttvModel$UGCVideoCollection(string2, n8, n9, string3);
        return shorttvModel$UGCVideoCollection;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ShorttvModel$UGCVideoCollection;
        if (!bl2) {
            return false;
        }
        object = (ShorttvModel$UGCVideoCollection)object;
        Object object2 = this.collectionId;
        Object object3 = ((ShorttvModel$UGCVideoCollection)object).collectionId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.videoNum;
        object3 = ((ShorttvModel$UGCVideoCollection)object).videoNum;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.position;
        object3 = ((ShorttvModel$UGCVideoCollection)object).position;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.collectionName;
        object = ((ShorttvModel$UGCVideoCollection)object).collectionName;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getCollectionId() {
        return this.collectionId;
    }

    public final String getCollectionName() {
        return this.collectionName;
    }

    public final Integer getPosition() {
        return this.position;
    }

    public final Integer getVideoNum() {
        return this.videoNum;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.collectionId;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.videoNum;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.position;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.collectionName;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setCollectionId(String string2) {
        this.collectionId = string2;
    }

    public final void setCollectionName(String string2) {
        this.collectionName = string2;
    }

    public final void setPosition(Integer n8) {
        this.position = n8;
    }

    public final void setVideoNum(Integer n8) {
        this.videoNum = n8;
    }

    public String toString() {
        String string2 = this.collectionId;
        Integer n8 = this.videoNum;
        Integer n9 = this.position;
        String string3 = this.collectionName;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCVideoCollection(collectionId=");
        stringBuilder.append(string2);
        stringBuilder.append(", videoNum=");
        stringBuilder.append(n8);
        stringBuilder.append(", position=");
        stringBuilder.append(n9);
        stringBuilder.append(", collectionName=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.collectionId;
        parcel.writeString((String)object);
        object = this.videoNum;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
        object = this.position;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
        object = this.collectionName;
        parcel.writeString((String)object);
    }
}

