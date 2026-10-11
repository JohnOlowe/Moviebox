/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv_pugc.ShorttvModel$StreamInfo$a;
import kotlin.jvm.internal.Intrinsics;

public final class ShorttvModel$StreamInfo
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final String codecName;
    private final Long duration;
    private final String format;
    private final String id;
    private final String idType;
    private final String resolutions;
    private final String signCookie;
    private final String size;
    private String url;

    static {
        ShorttvModel$StreamInfo$a shorttvModel$StreamInfo$a = new ShorttvModel$StreamInfo$a();
        CREATOR = shorttvModel$StreamInfo$a;
    }

    public ShorttvModel$StreamInfo(String string2, String string3, String string4, String string5, String string6, Long l8, String string7, String string8, String string9) {
        this.format = string2;
        this.id = string3;
        this.url = string4;
        this.resolutions = string5;
        this.size = string6;
        this.duration = l8;
        this.codecName = string7;
        this.signCookie = string8;
        this.idType = string9;
    }

    public static /* synthetic */ ShorttvModel$StreamInfo copy$default(ShorttvModel$StreamInfo shorttvModel$StreamInfo, String string2, String string3, String string4, String string5, String string6, Long l8, String string7, String string8, String string9, int n8, Object object) {
        ShorttvModel$StreamInfo shorttvModel$StreamInfo2 = shorttvModel$StreamInfo;
        int n9 = n8;
        int n10 = n8 & 1;
        String string10 = n10 != 0 ? shorttvModel$StreamInfo.format : string2;
        int n11 = n9 & 2;
        String string11 = n11 != 0 ? shorttvModel$StreamInfo2.id : string3;
        int n12 = n9 & 4;
        String string12 = n12 != 0 ? shorttvModel$StreamInfo2.url : string4;
        int n13 = n9 & 8;
        String string13 = n13 != 0 ? shorttvModel$StreamInfo2.resolutions : string5;
        int n14 = n9 & 0x10;
        String string14 = n14 != 0 ? shorttvModel$StreamInfo2.size : string6;
        int n15 = n9 & 0x20;
        Long l9 = n15 != 0 ? shorttvModel$StreamInfo2.duration : l8;
        int n16 = n9 & 0x40;
        String string15 = n16 != 0 ? shorttvModel$StreamInfo2.codecName : string7;
        int n17 = n9 & 0x80;
        String string16 = n17 != 0 ? shorttvModel$StreamInfo2.signCookie : string8;
        String string17 = (n9 &= 0x100) != 0 ? shorttvModel$StreamInfo2.idType : string9;
        string2 = string10;
        string3 = string11;
        string4 = string12;
        string5 = string13;
        string6 = string14;
        l8 = l9;
        string7 = string15;
        string8 = string16;
        string9 = string17;
        return shorttvModel$StreamInfo.copy(string10, string11, string12, string13, string14, l9, string15, string16, string17);
    }

    public final String component1() {
        return this.format;
    }

    public final String component2() {
        return this.id;
    }

    public final String component3() {
        return this.url;
    }

    public final String component4() {
        return this.resolutions;
    }

    public final String component5() {
        return this.size;
    }

    public final Long component6() {
        return this.duration;
    }

    public final String component7() {
        return this.codecName;
    }

    public final String component8() {
        return this.signCookie;
    }

    public final String component9() {
        return this.idType;
    }

    public final ShorttvModel$StreamInfo copy(String string2, String string3, String string4, String string5, String string6, Long l8, String string7, String string8, String string9) {
        ShorttvModel$StreamInfo shorttvModel$StreamInfo = new ShorttvModel$StreamInfo(string2, string3, string4, string5, string6, l8, string7, string8, string9);
        return shorttvModel$StreamInfo;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ShorttvModel$StreamInfo;
        if (!bl2) {
            return false;
        }
        object = (ShorttvModel$StreamInfo)object;
        Object object2 = this.format;
        Object object3 = ((ShorttvModel$StreamInfo)object).format;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.id;
        object3 = ((ShorttvModel$StreamInfo)object).id;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.url;
        object3 = ((ShorttvModel$StreamInfo)object).url;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.resolutions;
        object3 = ((ShorttvModel$StreamInfo)object).resolutions;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.size;
        object3 = ((ShorttvModel$StreamInfo)object).size;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.duration;
        object3 = ((ShorttvModel$StreamInfo)object).duration;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.codecName;
        object3 = ((ShorttvModel$StreamInfo)object).codecName;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.signCookie;
        object3 = ((ShorttvModel$StreamInfo)object).signCookie;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.idType;
        object = ((ShorttvModel$StreamInfo)object).idType;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getCodecName() {
        return this.codecName;
    }

    public final Long getDuration() {
        return this.duration;
    }

    public final String getFormat() {
        return this.format;
    }

    public final String getId() {
        return this.id;
    }

    public final String getIdType() {
        return this.idType;
    }

    public final String getResolutions() {
        return this.resolutions;
    }

    public final String getSignCookie() {
        return this.signCookie;
    }

    public final String getSize() {
        return this.size;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.format;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.id;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.url;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.resolutions;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.size;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.duration;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.codecName;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.signCookie;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.idType;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setUrl(String string2) {
        this.url = string2;
    }

    public String toString() {
        String string2 = this.format;
        String string3 = this.id;
        String string4 = this.url;
        String string5 = this.resolutions;
        String string6 = this.size;
        Long l8 = this.duration;
        String string7 = this.codecName;
        String string8 = this.signCookie;
        String string9 = this.idType;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("StreamInfo(format=");
        stringBuilder.append(string2);
        stringBuilder.append(", id=");
        stringBuilder.append(string3);
        stringBuilder.append(", url=");
        stringBuilder.append(string4);
        stringBuilder.append(", resolutions=");
        stringBuilder.append(string5);
        stringBuilder.append(", size=");
        stringBuilder.append(string6);
        stringBuilder.append(", duration=");
        stringBuilder.append(l8);
        stringBuilder.append(", codecName=");
        stringBuilder.append(string7);
        stringBuilder.append(", signCookie=");
        stringBuilder.append(string8);
        stringBuilder.append(", idType=");
        stringBuilder.append(string9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.format;
        parcel.writeString((String)object);
        object = this.id;
        parcel.writeString((String)object);
        object = this.url;
        parcel.writeString((String)object);
        object = this.resolutions;
        parcel.writeString((String)object);
        object = this.size;
        parcel.writeString((String)object);
        object = this.duration;
        if (object == null) {
            object = null;
            parcel.writeInt(0);
        } else {
            int n9 = 1;
            parcel.writeInt(n9);
            long l8 = (Long)object;
            parcel.writeLong(l8);
        }
        object = this.codecName;
        parcel.writeString((String)object);
        object = this.signCookie;
        parcel.writeString((String)object);
        object = this.idType;
        parcel.writeString((String)object);
    }
}

