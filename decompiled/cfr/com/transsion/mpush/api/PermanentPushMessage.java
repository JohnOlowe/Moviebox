/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.mpush.api.PermanentPushMessage$Creator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PermanentPushMessage
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String deeplink;
    private int id;
    private String image;
    private boolean isRefresh;
    private String subjectId;
    private String title;

    static {
        PermanentPushMessage$Creator permanentPushMessage$Creator = new PermanentPushMessage$Creator();
        CREATOR = permanentPushMessage$Creator;
    }

    public PermanentPushMessage(int n8, String string2, String string3, String string4, String string5) {
        this.id = n8;
        this.deeplink = string2;
        this.subjectId = string3;
        this.image = string4;
        this.title = string5;
    }

    public /* synthetic */ PermanentPushMessage(int n8, String string2, String string3, String string4, String string5, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n9 &= 1) != 0) {
            n8 = 0;
        }
        this(n8, string2, string3, string4, string5);
    }

    public static /* synthetic */ PermanentPushMessage copy$default(PermanentPushMessage permanentPushMessage, int n8, String object, String string2, String object2, String string3, int n9, Object object3) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = permanentPushMessage.id;
        }
        if ((n10 = n9 & 2) != 0) {
            object = permanentPushMessage.deeplink;
        }
        object3 = object;
        int n11 = n9 & 4;
        if (n11 != 0) {
            string2 = permanentPushMessage.subjectId;
        }
        String string4 = string2;
        n11 = n9 & 8;
        if (n11 != 0) {
            object2 = permanentPushMessage.image;
        }
        String string5 = object2;
        n11 = n9 & 0x10;
        if (n11 != 0) {
            string3 = permanentPushMessage.title;
        }
        String string6 = string3;
        object = permanentPushMessage;
        object2 = object3;
        string3 = string4;
        object3 = string6;
        return permanentPushMessage.copy(n8, (String)object2, string4, string5, string6);
    }

    public static /* synthetic */ void isRefresh$annotations() {
    }

    public final int component1() {
        return this.id;
    }

    public final String component2() {
        return this.deeplink;
    }

    public final String component3() {
        return this.subjectId;
    }

    public final String component4() {
        return this.image;
    }

    public final String component5() {
        return this.title;
    }

    public final PermanentPushMessage copy(int n8, String string2, String string3, String string4, String string5) {
        PermanentPushMessage permanentPushMessage = new PermanentPushMessage(n8, string2, string3, string4, string5);
        return permanentPushMessage;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof PermanentPushMessage;
        if (n8 == 0) {
            return false;
        }
        object = (PermanentPushMessage)object;
        n8 = this.id;
        int n9 = ((PermanentPushMessage)object).id;
        if (n8 != n9) {
            return false;
        }
        String string2 = this.deeplink;
        String string3 = ((PermanentPushMessage)object).deeplink;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.subjectId;
        string3 = ((PermanentPushMessage)object).subjectId;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.image;
        string3 = ((PermanentPushMessage)object).image;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.title;
        object = ((PermanentPushMessage)object).title;
        boolean bl2 = Intrinsics.c(string2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final int getId() {
        return this.id;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int n8;
        int n9 = this.id * 31;
        String string2 = this.deeplink;
        int n10 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string2 = this.subjectId;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string2 = this.image;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string2 = this.title;
        if (string2 != null) {
            n10 = string2.hashCode();
        }
        return n9 + n10;
    }

    public final boolean isRefresh() {
        return this.isRefresh;
    }

    public final void setDeeplink(String string2) {
        this.deeplink = string2;
    }

    public final void setId(int n8) {
        this.id = n8;
    }

    public final void setImage(String string2) {
        this.image = string2;
    }

    public final void setRefresh(boolean bl) {
        this.isRefresh = bl;
    }

    public final void setSubjectId(String string2) {
        this.subjectId = string2;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public String toString() {
        int n8 = this.id;
        String string2 = this.deeplink;
        String string3 = this.subjectId;
        String string4 = this.image;
        String string5 = this.title;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PermanentPushMessage(id=");
        stringBuilder.append(n8);
        stringBuilder.append(", deeplink=");
        stringBuilder.append(string2);
        stringBuilder.append(", subjectId=");
        stringBuilder.append(string3);
        stringBuilder.append(", image=");
        stringBuilder.append(string4);
        stringBuilder.append(", title=");
        stringBuilder.append(string5);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        n8 = this.id;
        parcel.writeInt(n8);
        String string2 = this.deeplink;
        parcel.writeString(string2);
        string2 = this.subjectId;
        parcel.writeString(string2);
        string2 = this.image;
        parcel.writeString(string2);
        string2 = this.title;
        parcel.writeString(string2);
    }
}

