/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.subtitle_download.bean.SubtitleItem$a;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class SubtitleItem
implements Parcelable,
Serializable {
    public static final Parcelable.Creator CREATOR;
    private Long delay;
    private Integer downloads;
    private Integer episode;
    private String id;
    private String lan;
    private String lanName;
    private String name;
    private Integer season;
    private Long size;
    private Integer type;
    private String url;

    static {
        SubtitleItem$a subtitleItem$a = new SubtitleItem$a();
        CREATOR = subtitleItem$a;
    }

    public SubtitleItem(String string2, String string3, String string4, String string5, String string6, Long l8, Long l9, Integer n8, Integer n9, Integer n10, Integer n11) {
        this.id = string2;
        this.lan = string3;
        this.lanName = string4;
        this.name = string5;
        this.url = string6;
        this.size = l8;
        this.delay = l9;
        this.season = n8;
        this.episode = n9;
        this.downloads = n10;
        this.type = n11;
    }

    public static /* synthetic */ SubtitleItem copy$default(SubtitleItem subtitleItem, String string2, String string3, String string4, String string5, String string6, Long l8, Long l9, Integer n8, Integer n9, Integer n10, Integer n11, int n12, Object object) {
        SubtitleItem subtitleItem2 = subtitleItem;
        int n13 = n12;
        int n14 = n12 & 1;
        String string7 = n14 != 0 ? subtitleItem.id : string2;
        int n15 = n13 & 2;
        String string8 = n15 != 0 ? subtitleItem2.lan : string3;
        int n16 = n13 & 4;
        String string9 = n16 != 0 ? subtitleItem2.lanName : string4;
        int n17 = n13 & 8;
        String string10 = n17 != 0 ? subtitleItem2.name : string5;
        int n18 = n13 & 0x10;
        String string11 = n18 != 0 ? subtitleItem2.url : string6;
        int n19 = n13 & 0x20;
        Long l10 = n19 != 0 ? subtitleItem2.size : l8;
        int n20 = n13 & 0x40;
        Long l11 = n20 != 0 ? subtitleItem2.delay : l9;
        int n21 = n13 & 0x80;
        Integer n22 = n21 != 0 ? subtitleItem2.season : n8;
        int n23 = n13 & 0x100;
        Integer n24 = n23 != 0 ? subtitleItem2.episode : n9;
        int n25 = n13 & 0x200;
        Integer n26 = n25 != 0 ? subtitleItem2.downloads : n10;
        Integer n27 = (n13 &= 0x400) != 0 ? subtitleItem2.type : n11;
        string2 = string7;
        string3 = string8;
        string4 = string9;
        string5 = string10;
        string6 = string11;
        l8 = l10;
        l9 = l11;
        n8 = n22;
        n9 = n24;
        n10 = n26;
        n11 = n27;
        return subtitleItem.copy(string7, string8, string9, string10, string11, l10, l11, n22, n24, n26, n27);
    }

    public final String component1() {
        return this.id;
    }

    public final Integer component10() {
        return this.downloads;
    }

    public final Integer component11() {
        return this.type;
    }

    public final String component2() {
        return this.lan;
    }

    public final String component3() {
        return this.lanName;
    }

    public final String component4() {
        return this.name;
    }

    public final String component5() {
        return this.url;
    }

    public final Long component6() {
        return this.size;
    }

    public final Long component7() {
        return this.delay;
    }

    public final Integer component8() {
        return this.season;
    }

    public final Integer component9() {
        return this.episode;
    }

    public final SubtitleItem copy(String string2, String string3, String string4, String string5, String string6, Long l8, Long l9, Integer n8, Integer n9, Integer n10, Integer n11) {
        SubtitleItem subtitleItem = new SubtitleItem(string2, string3, string4, string5, string6, l8, l9, n8, n9, n10, n11);
        return subtitleItem;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SubtitleItem;
        if (!bl2) {
            return false;
        }
        object = (SubtitleItem)object;
        Object object2 = this.id;
        Object object3 = ((SubtitleItem)object).id;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.lan;
        object3 = ((SubtitleItem)object).lan;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.lanName;
        object3 = ((SubtitleItem)object).lanName;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.name;
        object3 = ((SubtitleItem)object).name;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.url;
        object3 = ((SubtitleItem)object).url;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.size;
        object3 = ((SubtitleItem)object).size;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.delay;
        object3 = ((SubtitleItem)object).delay;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.season;
        object3 = ((SubtitleItem)object).season;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.episode;
        object3 = ((SubtitleItem)object).episode;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.downloads;
        object3 = ((SubtitleItem)object).downloads;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.type;
        object = ((SubtitleItem)object).type;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Long getDelay() {
        return this.delay;
    }

    public final Integer getDownloads() {
        return this.downloads;
    }

    public final Integer getEpisode() {
        return this.episode;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLan() {
        return this.lan;
    }

    public final String getLanAbbr() {
        String string2 = this.lan;
        String string3 = "in_id";
        boolean bl = Intrinsics.c(string2, string3);
        string2 = bl ? "in" : this.lan;
        return string2;
    }

    public final String getLanName() {
        return this.lanName;
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getSeason() {
        return this.season;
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

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.id;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.lan;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.lanName;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.name;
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
        object = this.size;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.delay;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.season;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.episode;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.downloads;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.type;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public final void setDelay(Long l8) {
        this.delay = l8;
    }

    public final void setDownloads(Integer n8) {
        this.downloads = n8;
    }

    public final void setEpisode(Integer n8) {
        this.episode = n8;
    }

    public final void setId(String string2) {
        this.id = string2;
    }

    public final void setLan(String string2) {
        this.lan = string2;
    }

    public final void setLanName(String string2) {
        this.lanName = string2;
    }

    public final void setName(String string2) {
        this.name = string2;
    }

    public final void setSeason(Integer n8) {
        this.season = n8;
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

    public String toString() {
        String string2 = this.id;
        String string3 = this.lan;
        String string4 = this.lanName;
        String string5 = this.name;
        String string6 = this.url;
        Long l8 = this.size;
        Long l9 = this.delay;
        Integer n8 = this.season;
        Integer n9 = this.episode;
        Integer n10 = this.downloads;
        Integer n11 = this.type;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SubtitleItem(id=");
        stringBuilder.append(string2);
        stringBuilder.append(", lan=");
        stringBuilder.append(string3);
        stringBuilder.append(", lanName=");
        stringBuilder.append(string4);
        stringBuilder.append(", name=");
        stringBuilder.append(string5);
        stringBuilder.append(", url=");
        stringBuilder.append(string6);
        stringBuilder.append(", size=");
        stringBuilder.append(l8);
        stringBuilder.append(", delay=");
        stringBuilder.append(l9);
        stringBuilder.append(", season=");
        stringBuilder.append(n8);
        stringBuilder.append(", episode=");
        stringBuilder.append(n9);
        stringBuilder.append(", downloads=");
        stringBuilder.append(n10);
        stringBuilder.append(", type=");
        stringBuilder.append(n11);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        long l8;
        Intrinsics.h(parcel, "dest");
        Object object = this.id;
        parcel.writeString((String)object);
        object = this.lan;
        parcel.writeString((String)object);
        object = this.lanName;
        parcel.writeString((String)object);
        object = this.name;
        parcel.writeString((String)object);
        object = this.url;
        parcel.writeString((String)object);
        object = this.size;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            l8 = (Long)object;
            parcel.writeLong(l8);
        }
        object = this.delay;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            l8 = (Long)object;
            parcel.writeLong(l8);
        }
        object = this.season;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
        object = this.episode;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
        object = this.downloads;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
        object = this.type;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
    }
}

