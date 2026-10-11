/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.PlayListIcon$a;
import kotlin.jvm.internal.Intrinsics;

public final class PlayListIcon
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String color;
    private String iconUrl;
    private Boolean isPic;
    private String name;

    static {
        PlayListIcon$a playListIcon$a = new PlayListIcon$a();
        CREATOR = playListIcon$a;
    }

    public PlayListIcon(String string2, String string3, Boolean bl, String string4) {
        this.color = string2;
        this.iconUrl = string3;
        this.isPic = bl;
        this.name = string4;
    }

    public static /* synthetic */ PlayListIcon copy$default(PlayListIcon playListIcon, String string2, String string3, Boolean bl, String string4, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = playListIcon.color;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = playListIcon.iconUrl;
        }
        if ((n9 = n8 & 4) != 0) {
            bl = playListIcon.isPic;
        }
        if ((n8 &= 8) != 0) {
            string4 = playListIcon.name;
        }
        return playListIcon.copy(string2, string3, bl, string4);
    }

    public final String component1() {
        return this.color;
    }

    public final String component2() {
        return this.iconUrl;
    }

    public final Boolean component3() {
        return this.isPic;
    }

    public final String component4() {
        return this.name;
    }

    public final PlayListIcon copy(String string2, String string3, Boolean bl, String string4) {
        PlayListIcon playListIcon = new PlayListIcon(string2, string3, bl, string4);
        return playListIcon;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof PlayListIcon;
        if (!bl2) {
            return false;
        }
        object = (PlayListIcon)object;
        Object object2 = this.color;
        Object object3 = ((PlayListIcon)object).color;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.iconUrl;
        object3 = ((PlayListIcon)object).iconUrl;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.isPic;
        object3 = ((PlayListIcon)object).isPic;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.name;
        object = ((PlayListIcon)object).name;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getColor() {
        return this.color;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.color;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.iconUrl;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.isPic;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.name;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public final Boolean isPic() {
        return this.isPic;
    }

    public final void setColor(String string2) {
        this.color = string2;
    }

    public final void setIconUrl(String string2) {
        this.iconUrl = string2;
    }

    public final void setName(String string2) {
        this.name = string2;
    }

    public final void setPic(Boolean bl) {
        this.isPic = bl;
    }

    public String toString() {
        String string2 = this.color;
        String string3 = this.iconUrl;
        Boolean bl = this.isPic;
        String string4 = this.name;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PlayListIcon(color=");
        stringBuilder.append(string2);
        stringBuilder.append(", iconUrl=");
        stringBuilder.append(string3);
        stringBuilder.append(", isPic=");
        stringBuilder.append(bl);
        stringBuilder.append(", name=");
        stringBuilder.append(string4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.color;
        parcel.writeString((String)object);
        object = this.iconUrl;
        parcel.writeString((String)object);
        object = this.isPic;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            int n9 = 1;
            parcel.writeInt(n9);
            n8 = ((Boolean)object).booleanValue() ? 1 : 0;
        }
        parcel.writeInt(n8);
        object = this.name;
        parcel.writeString((String)object);
    }
}

