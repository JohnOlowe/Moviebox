/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.api.bean;

import androidx.collection.s;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UGCVideoDownloadResource {
    private final String codecName;
    private final long duration;
    private final String format;
    private final String id;
    private final String idType;
    private final String resolutions;
    private final String signCookie;
    private final Long size;
    private final String url;

    public UGCVideoDownloadResource() {
        this(null, null, null, null, null, 0L, null, null, null, 511, null);
    }

    public UGCVideoDownloadResource(String string2, String string3, String string4, String string5, Long l8, long l9, String string6, String string7, String string8) {
        this.format = string2;
        this.id = string3;
        this.url = string4;
        this.resolutions = string5;
        this.size = l8;
        this.duration = l9;
        this.codecName = string6;
        this.signCookie = string7;
        this.idType = string8;
    }

    public /* synthetic */ UGCVideoDownloadResource(String object, String string2, String string3, String string4, Long object2, long l8, String string5, String string6, String string7, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        String string8;
        String string9;
        Long l9;
        String string10;
        String string11;
        String string12;
        String string13;
        int n9 = n8;
        int n10 = n8 & 1;
        String string14 = null;
        if (n10 != 0) {
            n10 = 0;
            string13 = null;
        } else {
            string13 = object;
        }
        int n11 = n9 & 2;
        if (n11 != 0) {
            n11 = 0;
            string12 = null;
        } else {
            string12 = string2;
        }
        int n12 = n9 & 4;
        if (n12 != 0) {
            n12 = 0;
            string11 = null;
        } else {
            string11 = string3;
        }
        int n13 = n9 & 8;
        if (n13 != 0) {
            n13 = 0;
            string10 = null;
        } else {
            string10 = string4;
        }
        int n14 = n9 & 0x10;
        if (n14 != 0) {
            n14 = 0;
            l9 = null;
        } else {
            l9 = object2;
        }
        int n15 = n9 & 0x20;
        long l10 = n15 != 0 ? 0L : l8;
        int n16 = n9 & 0x40;
        if (n16 != 0) {
            n16 = 0;
            string9 = null;
        } else {
            string9 = string5;
        }
        int n17 = n9 & 0x80;
        if (n17 != 0) {
            n17 = 0;
            string8 = null;
        } else {
            string8 = string6;
        }
        if ((n9 &= 0x100) == 0) {
            string14 = string7;
        }
        object = this;
        string2 = string13;
        string3 = string12;
        string4 = string11;
        object2 = string10;
        string6 = string9;
        string7 = string8;
        this(string13, string12, string11, string10, l9, l10, string9, string8, string14);
    }

    public static /* synthetic */ UGCVideoDownloadResource copy$default(UGCVideoDownloadResource uGCVideoDownloadResource, String string2, String string3, String string4, String string5, Long l8, long l9, String string6, String string7, String string8, int n8, Object object) {
        UGCVideoDownloadResource uGCVideoDownloadResource2 = uGCVideoDownloadResource;
        int n9 = n8;
        int n10 = n8 & 1;
        String string9 = n10 != 0 ? uGCVideoDownloadResource.format : string2;
        int n11 = n9 & 2;
        String string10 = n11 != 0 ? uGCVideoDownloadResource2.id : string3;
        int n12 = n9 & 4;
        String string11 = n12 != 0 ? uGCVideoDownloadResource2.url : string4;
        int n13 = n9 & 8;
        String string12 = n13 != 0 ? uGCVideoDownloadResource2.resolutions : string5;
        int n14 = n9 & 0x10;
        Long l10 = n14 != 0 ? uGCVideoDownloadResource2.size : l8;
        int n15 = n9 & 0x20;
        long l11 = n15 != 0 ? uGCVideoDownloadResource2.duration : l9;
        int n16 = n9 & 0x40;
        String string13 = n16 != 0 ? uGCVideoDownloadResource2.codecName : string6;
        int n17 = n9 & 0x80;
        String string14 = n17 != 0 ? uGCVideoDownloadResource2.signCookie : string7;
        String string15 = (n9 &= 0x100) != 0 ? uGCVideoDownloadResource2.idType : string8;
        string2 = string9;
        string3 = string10;
        string4 = string11;
        string5 = string12;
        l8 = l10;
        l9 = l11;
        string6 = string13;
        string7 = string14;
        string8 = string15;
        return uGCVideoDownloadResource.copy(string9, string10, string11, string12, l10, l11, string13, string14, string15);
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

    public final Long component5() {
        return this.size;
    }

    public final long component6() {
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

    public final UGCVideoDownloadResource copy(String string2, String string3, String string4, String string5, Long l8, long l9, String string6, String string7, String string8) {
        UGCVideoDownloadResource uGCVideoDownloadResource = new UGCVideoDownloadResource(string2, string3, string4, string5, l8, l9, string6, string7, string8);
        return uGCVideoDownloadResource;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof UGCVideoDownloadResource;
        if (!n8) {
            return false;
        }
        object = (UGCVideoDownloadResource)object;
        Object object2 = this.format;
        Object object3 = ((UGCVideoDownloadResource)object).format;
        n8 = Intrinsics.c(object2, object3);
        if (!n8) {
            return false;
        }
        object2 = this.id;
        object3 = ((UGCVideoDownloadResource)object).id;
        n8 = Intrinsics.c(object2, object3);
        if (!n8) {
            return false;
        }
        object2 = this.url;
        object3 = ((UGCVideoDownloadResource)object).url;
        n8 = Intrinsics.c(object2, object3);
        if (!n8) {
            return false;
        }
        object2 = this.resolutions;
        object3 = ((UGCVideoDownloadResource)object).resolutions;
        n8 = Intrinsics.c(object2, object3);
        if (!n8) {
            return false;
        }
        object2 = this.size;
        object3 = ((UGCVideoDownloadResource)object).size;
        n8 = Intrinsics.c(object2, object3);
        if (!n8) {
            return false;
        }
        long l8 = this.duration;
        long l9 = ((UGCVideoDownloadResource)object).duration;
        long l10 = l8 - l9;
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8) {
            return false;
        }
        object2 = this.codecName;
        object3 = ((UGCVideoDownloadResource)object).codecName;
        n8 = Intrinsics.c(object2, object3);
        if (!n8) {
            return false;
        }
        object2 = this.signCookie;
        object3 = ((UGCVideoDownloadResource)object).signCookie;
        n8 = Intrinsics.c(object2, object3);
        if (!n8) {
            return false;
        }
        object2 = this.idType;
        object = ((UGCVideoDownloadResource)object).idType;
        boolean bl2 = Intrinsics.c(object2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final String getCodecName() {
        return this.codecName;
    }

    public final long getDuration() {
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

    public final Long getSize() {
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
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        long l8 = this.duration;
        n8 = s.a(l8);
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

    public String toString() {
        String string2 = this.format;
        String string3 = this.id;
        String string4 = this.url;
        String string5 = this.resolutions;
        Long l8 = this.size;
        long l9 = this.duration;
        String string6 = this.codecName;
        String string7 = this.signCookie;
        String string8 = this.idType;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCVideoDownloadResource(format=");
        stringBuilder.append(string2);
        stringBuilder.append(", id=");
        stringBuilder.append(string3);
        stringBuilder.append(", url=");
        stringBuilder.append(string4);
        stringBuilder.append(", resolutions=");
        stringBuilder.append(string5);
        stringBuilder.append(", size=");
        stringBuilder.append(l8);
        stringBuilder.append(", duration=");
        stringBuilder.append(l9);
        stringBuilder.append(", codecName=");
        stringBuilder.append(string6);
        stringBuilder.append(", signCookie=");
        stringBuilder.append(string7);
        stringBuilder.append(", idType=");
        stringBuilder.append(string8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

