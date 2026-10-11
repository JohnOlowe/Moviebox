/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class Audio
implements Serializable {
    private Integer bitrate;
    private Long duration;
    private Integer size;
    private String url;

    public Audio(Integer n8, Long l8, Integer n9, String string2) {
        this.bitrate = n8;
        this.duration = l8;
        this.size = n9;
        this.url = string2;
    }

    public static /* synthetic */ Audio copy$default(Audio audio, Integer n8, Long l8, Integer n9, String string2, int n10, Object object) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            n8 = audio.bitrate;
        }
        if ((n11 = n10 & 2) != 0) {
            l8 = audio.duration;
        }
        if ((n11 = n10 & 4) != 0) {
            n9 = audio.size;
        }
        if ((n10 &= 8) != 0) {
            string2 = audio.url;
        }
        return audio.copy(n8, l8, n9, string2);
    }

    public final Integer component1() {
        return this.bitrate;
    }

    public final Long component2() {
        return this.duration;
    }

    public final Integer component3() {
        return this.size;
    }

    public final String component4() {
        return this.url;
    }

    public final Audio copy(Integer n8, Long l8, Integer n9, String string2) {
        Audio audio = new Audio(n8, l8, n9, string2);
        return audio;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof Audio;
        if (!bl2) {
            return false;
        }
        object = (Audio)object;
        Object object2 = this.bitrate;
        Number number = ((Audio)object).bitrate;
        bl2 = Intrinsics.c(object2, number);
        if (!bl2) {
            return false;
        }
        object2 = this.duration;
        number = ((Audio)object).duration;
        bl2 = Intrinsics.c(object2, number);
        if (!bl2) {
            return false;
        }
        object2 = this.size;
        number = ((Audio)object).size;
        bl2 = Intrinsics.c(object2, number);
        if (!bl2) {
            return false;
        }
        object2 = this.url;
        object = ((Audio)object).url;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Integer getBitrate() {
        return this.bitrate;
    }

    public final Long getDuration() {
        return this.duration;
    }

    public final Integer getSize() {
        return this.size;
    }

    public final String getUrl() {
        return this.url;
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
        Object object = this.duration;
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
        if (object != null) {
            n11 = ((String)object).hashCode();
        }
        return n9 + n11;
    }

    public final void setBitrate(Integer n8) {
        this.bitrate = n8;
    }

    public final void setDuration(Long l8) {
        this.duration = l8;
    }

    public final void setSize(Integer n8) {
        this.size = n8;
    }

    public final void setUrl(String string2) {
        this.url = string2;
    }

    public String toString() {
        Integer n8 = this.bitrate;
        Long l8 = this.duration;
        Integer n9 = this.size;
        String string2 = this.url;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Audio(bitrate=");
        stringBuilder.append(n8);
        stringBuilder.append(", duration=");
        stringBuilder.append(l8);
        stringBuilder.append(", size=");
        stringBuilder.append(n9);
        stringBuilder.append(", url=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

