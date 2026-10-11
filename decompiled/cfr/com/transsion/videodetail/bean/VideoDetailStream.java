/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.bean;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class VideoDetailStream
implements Serializable {
    private final String duration;
    private final List extCaptions;
    private final String format;
    private final String id;
    private final String resolutions;
    private final String signCookie;
    private final String size;
    private String url;

    public VideoDetailStream(String string2, String string3, String string4, String string5, String string6, String string7, String string8, List list2) {
        Intrinsics.h(string2, "format");
        Intrinsics.h(string3, "id");
        Intrinsics.h(string4, "url");
        Intrinsics.h(string5, "resolutions");
        Intrinsics.h(string6, "size");
        Intrinsics.h(string7, "duration");
        Intrinsics.h(string8, "signCookie");
        Intrinsics.h(list2, "extCaptions");
        this.format = string2;
        this.id = string3;
        this.url = string4;
        this.resolutions = string5;
        this.size = string6;
        this.duration = string7;
        this.signCookie = string8;
        this.extCaptions = list2;
    }

    public static /* synthetic */ VideoDetailStream copy$default(VideoDetailStream videoDetailStream, String string2, String string3, String string4, String string5, String string6, String string7, String string8, List list2, int n8, Object object) {
        VideoDetailStream videoDetailStream2 = videoDetailStream;
        int n9 = n8;
        int n10 = n8 & 1;
        String string9 = n10 != 0 ? videoDetailStream.format : string2;
        int n11 = n9 & 2;
        String string10 = n11 != 0 ? videoDetailStream2.id : string3;
        int n12 = n9 & 4;
        String string11 = n12 != 0 ? videoDetailStream2.url : string4;
        int n13 = n9 & 8;
        String string12 = n13 != 0 ? videoDetailStream2.resolutions : string5;
        int n14 = n9 & 0x10;
        String string13 = n14 != 0 ? videoDetailStream2.size : string6;
        int n15 = n9 & 0x20;
        String string14 = n15 != 0 ? videoDetailStream2.duration : string7;
        int n16 = n9 & 0x40;
        String string15 = n16 != 0 ? videoDetailStream2.signCookie : string8;
        List list3 = (n9 &= 0x80) != 0 ? videoDetailStream2.extCaptions : list2;
        string2 = string9;
        string3 = string10;
        string4 = string11;
        string5 = string12;
        string6 = string13;
        string7 = string14;
        string8 = string15;
        list2 = list3;
        return videoDetailStream.copy(string9, string10, string11, string12, string13, string14, string15, list3);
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
        return this.signCookie;
    }

    public final List component8() {
        return this.extCaptions;
    }

    public final VideoDetailStream copy(String string2, String string3, String string4, String string5, String string6, String string7, String string8, List list2) {
        Intrinsics.h(string2, "format");
        Intrinsics.h(string3, "id");
        Intrinsics.h(string4, "url");
        Intrinsics.h(string5, "resolutions");
        Intrinsics.h(string6, "size");
        Intrinsics.h(string7, "duration");
        Intrinsics.h(string8, "signCookie");
        Intrinsics.h(list2, "extCaptions");
        VideoDetailStream videoDetailStream = new VideoDetailStream(string2, string3, string4, string5, string6, string7, string8, list2);
        return videoDetailStream;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof VideoDetailStream;
        if (!bl2) {
            return false;
        }
        object = (VideoDetailStream)object;
        Object object2 = this.format;
        String string2 = ((VideoDetailStream)object).format;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.id;
        string2 = ((VideoDetailStream)object).id;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.url;
        string2 = ((VideoDetailStream)object).url;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.resolutions;
        string2 = ((VideoDetailStream)object).resolutions;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.size;
        string2 = ((VideoDetailStream)object).size;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.duration;
        string2 = ((VideoDetailStream)object).duration;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.signCookie;
        string2 = ((VideoDetailStream)object).signCookie;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.extCaptions;
        object = ((VideoDetailStream)object).extCaptions;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getDuration() {
        return this.duration;
    }

    public final List getExtCaptions() {
        return this.extCaptions;
    }

    public final String getFormat() {
        return this.format;
    }

    public final String getId() {
        return this.id;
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
        n9 = this.signCookie.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = ((Object)this.extCaptions).hashCode();
        return n8 + n9;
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
        String string8 = this.signCookie;
        List list2 = this.extCaptions;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("VideoDetailStream(format=");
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
        stringBuilder.append(", signCookie=");
        stringBuilder.append(string8);
        stringBuilder.append(", extCaptions=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

