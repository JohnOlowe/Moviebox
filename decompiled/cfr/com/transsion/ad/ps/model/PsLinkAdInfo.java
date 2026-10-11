/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ad.ps.model.PsLinkAdInfo$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PsLinkAdInfo
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String advertiserAvatar;
    private String advertiserAvatarPath;
    private String advertiserName;
    private String buttonText;
    private final String desc;
    private String path;
    private final String title;
    private String url;

    static {
        PsLinkAdInfo$a psLinkAdInfo$a = new PsLinkAdInfo$a();
        CREATOR = psLinkAdInfo$a;
    }

    public PsLinkAdInfo() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public PsLinkAdInfo(String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9) {
        this.advertiserName = string2;
        this.advertiserAvatar = string3;
        this.advertiserAvatarPath = string4;
        this.title = string5;
        this.desc = string6;
        this.buttonText = string7;
        this.url = string8;
        this.path = string9;
    }

    public /* synthetic */ PsLinkAdInfo(String object, String string2, String string3, String string4, String string5, String string6, String string7, String string8, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        String string9;
        String string10;
        String string11;
        String string12;
        String string13;
        String string14;
        String string15;
        int n9 = n8;
        int n10 = n8 & 1;
        String string16 = null;
        if (n10 != 0) {
            n10 = 0;
            string15 = null;
        } else {
            string15 = object;
        }
        int n11 = n9 & 2;
        if (n11 != 0) {
            n11 = 0;
            string14 = null;
        } else {
            string14 = string2;
        }
        int n12 = n9 & 4;
        if (n12 != 0) {
            n12 = 0;
            string13 = null;
        } else {
            string13 = string3;
        }
        int n13 = n9 & 8;
        if (n13 != 0) {
            n13 = 0;
            string12 = null;
        } else {
            string12 = string4;
        }
        int n14 = n9 & 0x10;
        if (n14 != 0) {
            n14 = 0;
            string11 = null;
        } else {
            string11 = string5;
        }
        int n15 = n9 & 0x20;
        if (n15 != 0) {
            n15 = 0;
            string10 = null;
        } else {
            string10 = string6;
        }
        int n16 = n9 & 0x40;
        if (n16 != 0) {
            n16 = 0;
            string9 = null;
        } else {
            string9 = string7;
        }
        if ((n9 &= 0x80) == 0) {
            string16 = string8;
        }
        object = this;
        string2 = string15;
        string3 = string14;
        string4 = string13;
        string5 = string12;
        string6 = string11;
        string7 = string10;
        string8 = string9;
        this(string15, string14, string13, string12, string11, string10, string9, string16);
    }

    public static /* synthetic */ PsLinkAdInfo copy$default(PsLinkAdInfo psLinkAdInfo, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, int n8, Object object) {
        PsLinkAdInfo psLinkAdInfo2 = psLinkAdInfo;
        int n9 = n8;
        int n10 = n8 & 1;
        String string10 = n10 != 0 ? psLinkAdInfo.advertiserName : string2;
        int n11 = n9 & 2;
        String string11 = n11 != 0 ? psLinkAdInfo2.advertiserAvatar : string3;
        int n12 = n9 & 4;
        String string12 = n12 != 0 ? psLinkAdInfo2.advertiserAvatarPath : string4;
        int n13 = n9 & 8;
        String string13 = n13 != 0 ? psLinkAdInfo2.title : string5;
        int n14 = n9 & 0x10;
        String string14 = n14 != 0 ? psLinkAdInfo2.desc : string6;
        int n15 = n9 & 0x20;
        String string15 = n15 != 0 ? psLinkAdInfo2.buttonText : string7;
        int n16 = n9 & 0x40;
        String string16 = n16 != 0 ? psLinkAdInfo2.url : string8;
        String string17 = (n9 &= 0x80) != 0 ? psLinkAdInfo2.path : string9;
        string2 = string10;
        string3 = string11;
        string4 = string12;
        string5 = string13;
        string6 = string14;
        string7 = string15;
        string8 = string16;
        string9 = string17;
        return psLinkAdInfo.copy(string10, string11, string12, string13, string14, string15, string16, string17);
    }

    public final String component1() {
        return this.advertiserName;
    }

    public final String component2() {
        return this.advertiserAvatar;
    }

    public final String component3() {
        return this.advertiserAvatarPath;
    }

    public final String component4() {
        return this.title;
    }

    public final String component5() {
        return this.desc;
    }

    public final String component6() {
        return this.buttonText;
    }

    public final String component7() {
        return this.url;
    }

    public final String component8() {
        return this.path;
    }

    public final PsLinkAdInfo copy(String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9) {
        PsLinkAdInfo psLinkAdInfo = new PsLinkAdInfo(string2, string3, string4, string5, string6, string7, string8, string9);
        return psLinkAdInfo;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof PsLinkAdInfo;
        if (!bl2) {
            return false;
        }
        object = (PsLinkAdInfo)object;
        String string2 = this.advertiserName;
        String string3 = ((PsLinkAdInfo)object).advertiserName;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.advertiserAvatar;
        string3 = ((PsLinkAdInfo)object).advertiserAvatar;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.advertiserAvatarPath;
        string3 = ((PsLinkAdInfo)object).advertiserAvatarPath;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.title;
        string3 = ((PsLinkAdInfo)object).title;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.desc;
        string3 = ((PsLinkAdInfo)object).desc;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.buttonText;
        string3 = ((PsLinkAdInfo)object).buttonText;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.url;
        string3 = ((PsLinkAdInfo)object).url;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.path;
        object = ((PsLinkAdInfo)object).path;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getAdvertiserAvatar() {
        return this.advertiserAvatar;
    }

    public final String getAdvertiserAvatarPath() {
        return this.advertiserAvatarPath;
    }

    public final String getAdvertiserName() {
        return this.advertiserName;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.advertiserName;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        String string3 = this.advertiserAvatar;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.advertiserAvatarPath;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.title;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.desc;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.buttonText;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.url;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.path;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        return n9 + n10;
    }

    public final void setAdvertiserAvatar(String string2) {
        this.advertiserAvatar = string2;
    }

    public final void setAdvertiserAvatarPath(String string2) {
        this.advertiserAvatarPath = string2;
    }

    public final void setAdvertiserName(String string2) {
        this.advertiserName = string2;
    }

    public final void setButtonText(String string2) {
        this.buttonText = string2;
    }

    public final void setPath(String string2) {
        this.path = string2;
    }

    public final void setUrl(String string2) {
        this.url = string2;
    }

    public String toString() {
        String string2 = this.advertiserName;
        String string3 = this.advertiserAvatar;
        String string4 = this.advertiserAvatarPath;
        String string5 = this.title;
        String string6 = this.desc;
        String string7 = this.buttonText;
        String string8 = this.url;
        String string9 = this.path;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PsLinkAdInfo(advertiserName=");
        stringBuilder.append(string2);
        stringBuilder.append(", advertiserAvatar=");
        stringBuilder.append(string3);
        stringBuilder.append(", advertiserAvatarPath=");
        stringBuilder.append(string4);
        stringBuilder.append(", title=");
        stringBuilder.append(string5);
        stringBuilder.append(", desc=");
        stringBuilder.append(string6);
        stringBuilder.append(", buttonText=");
        stringBuilder.append(string7);
        stringBuilder.append(", url=");
        stringBuilder.append(string8);
        stringBuilder.append(", path=");
        stringBuilder.append(string9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.advertiserName;
        parcel.writeString(string2);
        string2 = this.advertiserAvatar;
        parcel.writeString(string2);
        string2 = this.advertiserAvatarPath;
        parcel.writeString(string2);
        string2 = this.title;
        parcel.writeString(string2);
        string2 = this.desc;
        parcel.writeString(string2);
        string2 = this.buttonText;
        parcel.writeString(string2);
        string2 = this.url;
        parcel.writeString(string2);
        string2 = this.path;
        parcel.writeString(string2);
    }
}

