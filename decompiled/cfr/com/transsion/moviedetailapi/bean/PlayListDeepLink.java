/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.PlayListDeepLink$a;
import com.transsion.moviedetailapi.bean.PlayListDeepLink$b;
import kotlin.jvm.internal.Intrinsics;

public final class PlayListDeepLink
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public static final PlayListDeepLink$a Companion;
    private String category;
    private String label;
    private String recType;
    private String type;

    static {
        Object object = new PlayListDeepLink$a(null);
        Companion = object;
        CREATOR = object = new PlayListDeepLink$b();
    }

    public PlayListDeepLink(String string2, String string3, String string4, String string5) {
        this.type = string2;
        this.category = string3;
        this.recType = string4;
        this.label = string5;
    }

    public static /* synthetic */ PlayListDeepLink copy$default(PlayListDeepLink playListDeepLink, String string2, String string3, String string4, String string5, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = playListDeepLink.type;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = playListDeepLink.category;
        }
        if ((n9 = n8 & 4) != 0) {
            string4 = playListDeepLink.recType;
        }
        if ((n8 &= 8) != 0) {
            string5 = playListDeepLink.label;
        }
        return playListDeepLink.copy(string2, string3, string4, string5);
    }

    public final String component1() {
        return this.type;
    }

    public final String component2() {
        return this.category;
    }

    public final String component3() {
        return this.recType;
    }

    public final String component4() {
        return this.label;
    }

    public final PlayListDeepLink copy(String string2, String string3, String string4, String string5) {
        PlayListDeepLink playListDeepLink = new PlayListDeepLink(string2, string3, string4, string5);
        return playListDeepLink;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof PlayListDeepLink;
        if (!bl2) {
            return false;
        }
        object = (PlayListDeepLink)object;
        String string2 = this.type;
        String string3 = ((PlayListDeepLink)object).type;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.category;
        string3 = ((PlayListDeepLink)object).category;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.recType;
        string3 = ((PlayListDeepLink)object).recType;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.label;
        object = ((PlayListDeepLink)object).label;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getRecType() {
        return this.recType;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.type;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        String string3 = this.category;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.recType;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.label;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        return n9 + n10;
    }

    public final void setCategory(String string2) {
        this.category = string2;
    }

    public final void setLabel(String string2) {
        this.label = string2;
    }

    public final void setRecType(String string2) {
        this.recType = string2;
    }

    public final void setType(String string2) {
        this.type = string2;
    }

    public String toString() {
        String string2 = this.type;
        String string3 = this.category;
        String string4 = this.recType;
        String string5 = this.label;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PlayListDeepLink(type=");
        stringBuilder.append(string2);
        stringBuilder.append(", category=");
        stringBuilder.append(string3);
        stringBuilder.append(", recType=");
        stringBuilder.append(string4);
        stringBuilder.append(", label=");
        stringBuilder.append(string5);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.type;
        parcel.writeString(string2);
        string2 = this.category;
        parcel.writeString(string2);
        string2 = this.recType;
        parcel.writeString(string2);
        string2 = this.label;
        parcel.writeString(string2);
    }
}

