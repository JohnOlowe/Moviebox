/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class PreVideoAddress
implements Serializable {
    private Integer bitrate;
    private String definition;
    private Integer duration;
    private Integer fps;
    private Integer height;
    private String resolution;
    private Long size;
    private Integer type;
    private String url;
    private String videoId;
    private Integer width;

    public PreVideoAddress(Integer n8, String string2, Integer n9, Integer n10, Integer n11, Long l8, Integer n12, String string3, String string4, Integer n13, String string5) {
        this.bitrate = n8;
        this.definition = string2;
        this.duration = n9;
        this.fps = n10;
        this.height = n11;
        this.size = l8;
        this.type = n12;
        this.url = string3;
        this.videoId = string4;
        this.width = n13;
        this.resolution = string5;
    }

    public static /* synthetic */ PreVideoAddress copy$default(PreVideoAddress preVideoAddress, Integer n8, String string2, Integer n9, Integer n10, Integer n11, Long l8, Integer n12, String string3, String string4, Integer n13, String string5, int n14, Object object) {
        PreVideoAddress preVideoAddress2 = preVideoAddress;
        int n15 = n14;
        int n16 = n14 & 1;
        Integer n17 = n16 != 0 ? preVideoAddress.bitrate : n8;
        int n18 = n15 & 2;
        String string6 = n18 != 0 ? preVideoAddress2.definition : string2;
        int n19 = n15 & 4;
        Integer n20 = n19 != 0 ? preVideoAddress2.duration : n9;
        int n21 = n15 & 8;
        Integer n22 = n21 != 0 ? preVideoAddress2.fps : n10;
        int n23 = n15 & 0x10;
        Integer n24 = n23 != 0 ? preVideoAddress2.height : n11;
        int n25 = n15 & 0x20;
        Long l9 = n25 != 0 ? preVideoAddress2.size : l8;
        int n26 = n15 & 0x40;
        Integer n27 = n26 != 0 ? preVideoAddress2.type : n12;
        int n28 = n15 & 0x80;
        String string7 = n28 != 0 ? preVideoAddress2.url : string3;
        int n29 = n15 & 0x100;
        String string8 = n29 != 0 ? preVideoAddress2.videoId : string4;
        int n30 = n15 & 0x200;
        Integer n31 = n30 != 0 ? preVideoAddress2.width : n13;
        String string9 = (n15 &= 0x400) != 0 ? preVideoAddress2.resolution : string5;
        n8 = n17;
        string2 = string6;
        n9 = n20;
        n10 = n22;
        n11 = n24;
        l8 = l9;
        n12 = n27;
        string3 = string7;
        string4 = string8;
        n13 = n31;
        string5 = string9;
        return preVideoAddress.copy(n17, string6, n20, n22, n24, l9, n27, string7, string8, n31, string9);
    }

    public final Integer component1() {
        return this.bitrate;
    }

    public final Integer component10() {
        return this.width;
    }

    public final String component11() {
        return this.resolution;
    }

    public final String component2() {
        return this.definition;
    }

    public final Integer component3() {
        return this.duration;
    }

    public final Integer component4() {
        return this.fps;
    }

    public final Integer component5() {
        return this.height;
    }

    public final Long component6() {
        return this.size;
    }

    public final Integer component7() {
        return this.type;
    }

    public final String component8() {
        return this.url;
    }

    public final String component9() {
        return this.videoId;
    }

    public final PreVideoAddress copy(Integer n8, String string2, Integer n9, Integer n10, Integer n11, Long l8, Integer n12, String string3, String string4, Integer n13, String string5) {
        PreVideoAddress preVideoAddress = new PreVideoAddress(n8, string2, n9, n10, n11, l8, n12, string3, string4, n13, string5);
        return preVideoAddress;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof PreVideoAddress;
        if (!bl2) {
            return false;
        }
        object = (PreVideoAddress)object;
        Object object2 = this.bitrate;
        Object object3 = ((PreVideoAddress)object).bitrate;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.definition;
        object3 = ((PreVideoAddress)object).definition;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.duration;
        object3 = ((PreVideoAddress)object).duration;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.fps;
        object3 = ((PreVideoAddress)object).fps;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.height;
        object3 = ((PreVideoAddress)object).height;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.size;
        object3 = ((PreVideoAddress)object).size;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.type;
        object3 = ((PreVideoAddress)object).type;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.url;
        object3 = ((PreVideoAddress)object).url;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.videoId;
        object3 = ((PreVideoAddress)object).videoId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.width;
        object3 = ((PreVideoAddress)object).width;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.resolution;
        object = ((PreVideoAddress)object).resolution;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Integer getBitrate() {
        return this.bitrate;
    }

    public final String getDefinition() {
        return this.definition;
    }

    public final Integer getDuration() {
        return this.duration;
    }

    public final Integer getFps() {
        return this.fps;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final String getResolution() {
        return this.resolution;
    }

    public final Long getSize() {
        return this.size;
    }

    public final Integer getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public int hashCode() {
        int n8;
        int n9;
        Integer n10 = this.bitrate;
        int n11 = 0;
        if (n10 == null) {
            n9 = 0;
            n10 = null;
        } else {
            n9 = ((Object)n10).hashCode();
        }
        n9 *= 31;
        Object object = this.definition;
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
        object = this.fps;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.height;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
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
        object = this.type;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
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
        object = this.videoId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.width;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.resolution;
        if (object != null) {
            n11 = ((String)object).hashCode();
        }
        return n9 + n11;
    }

    public final void setBitrate(Integer n8) {
        this.bitrate = n8;
    }

    public final void setDefinition(String string2) {
        this.definition = string2;
    }

    public final void setDuration(Integer n8) {
        this.duration = n8;
    }

    public final void setFps(Integer n8) {
        this.fps = n8;
    }

    public final void setHeight(Integer n8) {
        this.height = n8;
    }

    public final void setResolution(String string2) {
        this.resolution = string2;
    }

    public final void setSize(Long l8) {
        this.size = l8;
    }

    public final void setType(Integer n8) {
        this.type = n8;
    }

    public final void setUrl(String string2) {
        this.url = string2;
    }

    public final void setVideoId(String string2) {
        this.videoId = string2;
    }

    public final void setWidth(Integer n8) {
        this.width = n8;
    }

    public String toString() {
        Integer n8 = this.bitrate;
        String string2 = this.definition;
        Integer n9 = this.duration;
        Integer n10 = this.fps;
        Integer n11 = this.height;
        Long l8 = this.size;
        Integer n12 = this.type;
        String string3 = this.url;
        String string4 = this.videoId;
        Integer n13 = this.width;
        String string5 = this.resolution;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PreVideoAddress(bitrate=");
        stringBuilder.append(n8);
        stringBuilder.append(", definition=");
        stringBuilder.append(string2);
        stringBuilder.append(", duration=");
        stringBuilder.append(n9);
        stringBuilder.append(", fps=");
        stringBuilder.append(n10);
        stringBuilder.append(", height=");
        stringBuilder.append(n11);
        stringBuilder.append(", size=");
        stringBuilder.append(l8);
        stringBuilder.append(", type=");
        stringBuilder.append(n12);
        stringBuilder.append(", url=");
        stringBuilder.append(string3);
        stringBuilder.append(", videoId=");
        stringBuilder.append(string4);
        stringBuilder.append(", width=");
        stringBuilder.append(n13);
        stringBuilder.append(", resolution=");
        stringBuilder.append(string5);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

