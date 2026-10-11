/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.api.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class UGCVideoPlayStream
implements Serializable {
    private final String codecName;
    private final String duration;
    private String format;
    private final String id;
    private String idType;
    private final String resolutions;
    private final String signCookie;
    private final String size;
    private String url;

    public UGCVideoPlayStream(String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10) {
        Intrinsics.h(string2, "format");
        Intrinsics.h(string3, "id");
        Intrinsics.h(string4, "url");
        Intrinsics.h(string5, "resolutions");
        Intrinsics.h(string6, "size");
        Intrinsics.h(string7, "duration");
        Intrinsics.h(string8, "codecName");
        Intrinsics.h(string9, "signCookie");
        Intrinsics.h(string10, "idType");
        this.format = string2;
        this.id = string3;
        this.url = string4;
        this.resolutions = string5;
        this.size = string6;
        this.duration = string7;
        this.codecName = string8;
        this.signCookie = string9;
        this.idType = string10;
    }

    public static /* synthetic */ UGCVideoPlayStream copy$default(UGCVideoPlayStream uGCVideoPlayStream, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10, int n8, Object object) {
        UGCVideoPlayStream uGCVideoPlayStream2 = uGCVideoPlayStream;
        int n9 = n8;
        int n10 = n8 & 1;
        String string11 = n10 != 0 ? uGCVideoPlayStream.format : string2;
        int n11 = n9 & 2;
        String string12 = n11 != 0 ? uGCVideoPlayStream2.id : string3;
        int n12 = n9 & 4;
        String string13 = n12 != 0 ? uGCVideoPlayStream2.url : string4;
        int n13 = n9 & 8;
        String string14 = n13 != 0 ? uGCVideoPlayStream2.resolutions : string5;
        int n14 = n9 & 0x10;
        String string15 = n14 != 0 ? uGCVideoPlayStream2.size : string6;
        int n15 = n9 & 0x20;
        String string16 = n15 != 0 ? uGCVideoPlayStream2.duration : string7;
        int n16 = n9 & 0x40;
        String string17 = n16 != 0 ? uGCVideoPlayStream2.codecName : string8;
        int n17 = n9 & 0x80;
        String string18 = n17 != 0 ? uGCVideoPlayStream2.signCookie : string9;
        String string19 = (n9 &= 0x100) != 0 ? uGCVideoPlayStream2.idType : string10;
        string2 = string11;
        string3 = string12;
        string4 = string13;
        string5 = string14;
        string6 = string15;
        string7 = string16;
        string8 = string17;
        string9 = string18;
        string10 = string19;
        return uGCVideoPlayStream.copy(string11, string12, string13, string14, string15, string16, string17, string18, string19);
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

    public final String component6() {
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

    public final UGCVideoPlayStream copy(String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10) {
        Intrinsics.h(string2, "format");
        Intrinsics.h(string3, "id");
        Intrinsics.h(string4, "url");
        Intrinsics.h(string5, "resolutions");
        Intrinsics.h(string6, "size");
        Intrinsics.h(string7, "duration");
        Intrinsics.h(string8, "codecName");
        Intrinsics.h(string9, "signCookie");
        Intrinsics.h(string10, "idType");
        UGCVideoPlayStream uGCVideoPlayStream = new UGCVideoPlayStream(string2, string3, string4, string5, string6, string7, string8, string9, string10);
        return uGCVideoPlayStream;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UGCVideoPlayStream;
        if (!bl2) {
            return false;
        }
        object = (UGCVideoPlayStream)object;
        String string2 = this.format;
        String string3 = ((UGCVideoPlayStream)object).format;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.id;
        string3 = ((UGCVideoPlayStream)object).id;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.url;
        string3 = ((UGCVideoPlayStream)object).url;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.resolutions;
        string3 = ((UGCVideoPlayStream)object).resolutions;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.size;
        string3 = ((UGCVideoPlayStream)object).size;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.duration;
        string3 = ((UGCVideoPlayStream)object).duration;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.codecName;
        string3 = ((UGCVideoPlayStream)object).codecName;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.signCookie;
        string3 = ((UGCVideoPlayStream)object).signCookie;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.idType;
        object = ((UGCVideoPlayStream)object).idType;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getCodecName() {
        return this.codecName;
    }

    public final String getDuration() {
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
        int n8 = this.format.hashCode() * 31;
        int n9 = this.id.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.url.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.resolutions.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.size.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.duration.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.codecName.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.signCookie.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.idType.hashCode();
        return n8 + n9;
    }

    public final boolean isOnline() {
        return StringsKt.W(this.url, "http", false, 2, null);
    }

    public final void setFormat(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.format = string2;
    }

    public final void setIdType(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.idType = string2;
    }

    public final void setUrl(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.url = string2;
    }

    public String toString() {
        String string2 = this.format;
        String string3 = this.id;
        String string4 = this.url;
        String string5 = this.resolutions;
        String string6 = this.size;
        String string7 = this.duration;
        String string8 = this.codecName;
        String string9 = this.signCookie;
        String string10 = this.idType;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCVideoPlayStream(format=");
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
        stringBuilder.append(string7);
        stringBuilder.append(", codecName=");
        stringBuilder.append(string8);
        stringBuilder.append(", signCookie=");
        stringBuilder.append(string9);
        stringBuilder.append(", idType=");
        stringBuilder.append(string10);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

