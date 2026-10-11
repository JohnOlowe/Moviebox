/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.search.bean.VerticalRank$a;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class VerticalRank
implements Parcelable,
Serializable {
    public static final Parcelable.Creator CREATOR;
    private Integer count;
    private Cover cover;
    private String deeplink;
    private String description;
    private String title;

    static {
        VerticalRank$a verticalRank$a = new VerticalRank$a();
        CREATOR = verticalRank$a;
    }

    public VerticalRank(String string2, String string3, String string4, Cover cover, Integer n8) {
        this.title = string2;
        this.description = string3;
        this.deeplink = string4;
        this.cover = cover;
        this.count = n8;
    }

    public static /* synthetic */ VerticalRank copy$default(VerticalRank verticalRank, String string2, String object, String string3, Cover object2, Integer object3, int n8, Object object4) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = verticalRank.title;
        }
        if ((n9 = n8 & 2) != 0) {
            object = verticalRank.description;
        }
        object4 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            string3 = verticalRank.deeplink;
        }
        String string4 = string3;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = verticalRank.cover;
        }
        Cover cover = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            object3 = verticalRank.count;
        }
        Integer n11 = object3;
        object = verticalRank;
        string3 = string2;
        object2 = object4;
        object3 = string4;
        object4 = n11;
        return verticalRank.copy(string2, (String)object2, string4, cover, n11);
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.description;
    }

    public final String component3() {
        return this.deeplink;
    }

    public final Cover component4() {
        return this.cover;
    }

    public final Integer component5() {
        return this.count;
    }

    public final VerticalRank copy(String string2, String string3, String string4, Cover cover, Integer n8) {
        VerticalRank verticalRank = new VerticalRank(string2, string3, string4, cover, n8);
        return verticalRank;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof VerticalRank;
        if (!bl2) {
            return false;
        }
        object = (VerticalRank)object;
        Object object2 = this.title;
        Object object3 = ((VerticalRank)object).title;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.description;
        object3 = ((VerticalRank)object).description;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.deeplink;
        object3 = ((VerticalRank)object).deeplink;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.cover;
        object3 = ((VerticalRank)object).cover;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.count;
        object = ((VerticalRank)object).count;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Integer getCount() {
        return this.count;
    }

    public final Cover getCover() {
        return this.cover;
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.title;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.description;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.deeplink;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.cover;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((Cover)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.count;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public final void setCount(Integer n8) {
        this.count = n8;
    }

    public final void setCover(Cover cover) {
        this.cover = cover;
    }

    public final void setDeeplink(String string2) {
        this.deeplink = string2;
    }

    public final void setDescription(String string2) {
        this.description = string2;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public String toString() {
        String string2 = this.title;
        String string3 = this.description;
        String string4 = this.deeplink;
        Cover cover = this.cover;
        Integer n8 = this.count;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("VerticalRank(title=");
        stringBuilder.append(string2);
        stringBuilder.append(", description=");
        stringBuilder.append(string3);
        stringBuilder.append(", deeplink=");
        stringBuilder.append(string4);
        stringBuilder.append(", cover=");
        stringBuilder.append(cover);
        stringBuilder.append(", count=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.title;
        parcel.writeString((String)object);
        object = this.description;
        parcel.writeString((String)object);
        object = this.deeplink;
        parcel.writeString((String)object);
        object = this.cover;
        parcel.writeSerializable((Serializable)object);
        object = this.count;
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

