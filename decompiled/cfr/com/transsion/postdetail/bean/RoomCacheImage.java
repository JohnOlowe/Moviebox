/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.postdetail.bean.RoomCacheImage$a;
import kotlin.jvm.internal.Intrinsics;

public final class RoomCacheImage
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private int type;
    private String url;
    private Integer width;

    static {
        RoomCacheImage$a roomCacheImage$a = new RoomCacheImage$a();
        CREATOR = roomCacheImage$a;
    }

    public RoomCacheImage(String string2, int n8, Integer n9) {
        Intrinsics.h(string2, "url");
        this.url = string2;
        this.type = n8;
        this.width = n9;
    }

    public static /* synthetic */ RoomCacheImage copy$default(RoomCacheImage roomCacheImage, String string2, int n8, Integer n9, int n10, Object object) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            string2 = roomCacheImage.url;
        }
        if ((n11 = n10 & 2) != 0) {
            n8 = roomCacheImage.type;
        }
        if ((n10 &= 4) != 0) {
            n9 = roomCacheImage.width;
        }
        return roomCacheImage.copy(string2, n8, n9);
    }

    public final String component1() {
        return this.url;
    }

    public final int component2() {
        return this.type;
    }

    public final Integer component3() {
        return this.width;
    }

    public final RoomCacheImage copy(String string2, int n8, Integer n9) {
        Intrinsics.h(string2, "url");
        RoomCacheImage roomCacheImage = new RoomCacheImage(string2, n8, n9);
        return roomCacheImage;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof RoomCacheImage;
        if (n8 == 0) {
            return false;
        }
        object = (RoomCacheImage)object;
        Object object2 = this.url;
        String string2 = ((RoomCacheImage)object).url;
        n8 = Intrinsics.c(object2, string2);
        if (n8 == 0) {
            return false;
        }
        n8 = this.type;
        int n9 = ((RoomCacheImage)object).type;
        if (n8 != n9) {
            return false;
        }
        object2 = this.width;
        object = ((RoomCacheImage)object).width;
        boolean bl2 = Intrinsics.c(object2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final int getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public int hashCode() {
        String string2 = this.url;
        int n8 = string2.hashCode() * 31;
        int n9 = this.type;
        n8 = (n8 + n9) * 31;
        Integer n10 = this.width;
        if (n10 == null) {
            n9 = 0;
            n10 = null;
        } else {
            n9 = ((Object)n10).hashCode();
        }
        return n8 + n9;
    }

    public final void setType(int n8) {
        this.type = n8;
    }

    public final void setUrl(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.url = string2;
    }

    public final void setWidth(Integer n8) {
        this.width = n8;
    }

    public String toString() {
        String string2 = this.url;
        int n8 = this.type;
        Integer n9 = this.width;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RoomCacheImage(url=");
        stringBuilder.append(string2);
        stringBuilder.append(", type=");
        stringBuilder.append(n8);
        stringBuilder.append(", width=");
        stringBuilder.append(n9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.url;
        parcel.writeString((String)object);
        n8 = this.type;
        parcel.writeInt(n8);
        object = this.width;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            int n9 = 1;
            parcel.writeInt(n9);
            n8 = (Integer)object;
        }
        parcel.writeInt(n8);
    }
}

