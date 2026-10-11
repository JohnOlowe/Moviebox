/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class Video
implements Serializable {
    private Integer bitrate;
    private Integer definition;
    private Integer duration;
    private Integer fps;
    private Integer height;
    private String resolution;
    private Integer size;
    private String url;
    private Integer width;

    public Video(Integer n8, Integer n9, Integer n10, Integer n11, Integer n12, Integer n13, String string2, Integer n14, String string3) {
        this.bitrate = n8;
        this.definition = n9;
        this.duration = n10;
        this.fps = n11;
        this.height = n12;
        this.size = n13;
        this.url = string2;
        this.width = n14;
        this.resolution = string3;
    }

    public static /* synthetic */ Video copy$default(Video video, Integer n8, Integer n9, Integer n10, Integer n11, Integer n12, Integer n13, String string2, Integer n14, String string3, int n15, Object object) {
        Video video2 = video;
        int n16 = n15;
        int n17 = n15 & 1;
        Integer n18 = n17 != 0 ? video.bitrate : n8;
        int n19 = n16 & 2;
        Integer n20 = n19 != 0 ? video2.definition : n9;
        int n21 = n16 & 4;
        Integer n22 = n21 != 0 ? video2.duration : n10;
        int n23 = n16 & 8;
        Integer n24 = n23 != 0 ? video2.fps : n11;
        int n25 = n16 & 0x10;
        Integer n26 = n25 != 0 ? video2.height : n12;
        int n27 = n16 & 0x20;
        Integer n28 = n27 != 0 ? video2.size : n13;
        int n29 = n16 & 0x40;
        String string4 = n29 != 0 ? video2.url : string2;
        int n30 = n16 & 0x80;
        Integer n31 = n30 != 0 ? video2.width : n14;
        String string5 = (n16 &= 0x100) != 0 ? video2.resolution : string3;
        n8 = n18;
        n9 = n20;
        n10 = n22;
        n11 = n24;
        n12 = n26;
        n13 = n28;
        string2 = string4;
        n14 = n31;
        string3 = string5;
        return video.copy(n18, n20, n22, n24, n26, n28, string4, n31, string5);
    }

    public final Integer component1() {
        return this.bitrate;
    }

    public final Integer component2() {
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

    public final Integer component6() {
        return this.size;
    }

    public final String component7() {
        return this.url;
    }

    public final Integer component8() {
        return this.width;
    }

    public final String component9() {
        return this.resolution;
    }

    public final Video copy(Integer n8, Integer n9, Integer n10, Integer n11, Integer n12, Integer n13, String string2, Integer n14, String string3) {
        Video video = new Video(n8, n9, n10, n11, n12, n13, string2, n14, string3);
        return video;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof Video;
        if (!bl2) {
            return false;
        }
        object = (Video)object;
        Object object2 = this.bitrate;
        Object object3 = ((Video)object).bitrate;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.definition;
        object3 = ((Video)object).definition;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.duration;
        object3 = ((Video)object).duration;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.fps;
        object3 = ((Video)object).fps;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.height;
        object3 = ((Video)object).height;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.size;
        object3 = ((Video)object).size;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.url;
        object3 = ((Video)object).url;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.width;
        object3 = ((Video)object).width;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.resolution;
        object = ((Video)object).resolution;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Integer getBitrate() {
        return this.bitrate;
    }

    public final Integer getDefinition() {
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

    public final Integer getSize() {
        return this.size;
    }

    public final String getUrl() {
        return this.url;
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
            n8 = object.hashCode();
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
        object = this.url;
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

    public final void setDefinition(Integer n8) {
        this.definition = n8;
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

    public final void setSize(Integer n8) {
        this.size = n8;
    }

    public final void setUrl(String string2) {
        this.url = string2;
    }

    public final void setWidth(Integer n8) {
        this.width = n8;
    }

    public String toString() {
        Integer n8 = this.bitrate;
        Integer n9 = this.definition;
        Integer n10 = this.duration;
        Integer n11 = this.fps;
        Integer n12 = this.height;
        Integer n13 = this.size;
        String string2 = this.url;
        Integer n14 = this.width;
        String string3 = this.resolution;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Video(bitrate=");
        stringBuilder.append(n8);
        stringBuilder.append(", definition=");
        stringBuilder.append(n9);
        stringBuilder.append(", duration=");
        stringBuilder.append(n10);
        stringBuilder.append(", fps=");
        stringBuilder.append(n11);
        stringBuilder.append(", height=");
        stringBuilder.append(n12);
        stringBuilder.append(", size=");
        stringBuilder.append(n13);
        stringBuilder.append(", url=");
        stringBuilder.append(string2);
        stringBuilder.append(", width=");
        stringBuilder.append(n14);
        stringBuilder.append(", resolution=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

