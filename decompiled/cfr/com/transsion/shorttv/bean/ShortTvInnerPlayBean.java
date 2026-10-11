/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.bean;

import androidx.collection.s;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvInnerPlayBean {
    private final String coverUrl;
    private final String description;
    private final int ep;
    private final String id;
    private final long progress;
    private final int se;
    private final String subjectId;
    private final String subtitleSelectId;
    private final String thumbnail;
    private final long timeStamp;
    private final String title;
    private final int totalEp;
    private final String videoId;
    private final String videoUrl;

    public ShortTvInnerPlayBean(String string2, String string3, int n8, int n9, int n10, long l8, String string4, String string5, String string6, String string7, String string8, String string9, long l9, String string10) {
        Intrinsics.h(string2, "subjectId");
        Intrinsics.h(string3, "id");
        this.subjectId = string2;
        this.id = string3;
        this.ep = n8;
        this.se = n9;
        this.totalEp = n10;
        this.progress = l8;
        this.title = string4;
        this.description = string5;
        this.coverUrl = string6;
        this.thumbnail = string7;
        this.videoId = string8;
        this.videoUrl = string9;
        this.timeStamp = l9;
        this.subtitleSelectId = string10;
    }

    public /* synthetic */ ShortTvInnerPlayBean(String string2, String string3, int n8, int n9, int n10, long l8, String string4, String string5, String string6, String string7, String string8, String string9, long l9, String string10, int n11, DefaultConstructorMarker defaultConstructorMarker) {
        int n12 = n11;
        int n13 = n11 & 4;
        int n14 = n13 != 0 ? 0 : n8;
        n13 = n12 & 8;
        int n15 = n13 != 0 ? 0 : n9;
        n13 = n12 & 0x10;
        int n16 = n13 != 0 ? 0 : n10;
        n13 = n12 & 0x20;
        long l10 = 0L;
        long l11 = n13 != 0 ? l10 : l8;
        n13 = n12 & 0x40;
        String string11 = n13 != 0 ? null : string4;
        n13 = n12 & 0x80;
        String string12 = n13 != 0 ? null : string5;
        n13 = n12 & 0x100;
        String string13 = n13 != 0 ? null : string6;
        n13 = n12 & 0x200;
        String string14 = n13 != 0 ? null : string7;
        n13 = n12 & 0x400;
        String string15 = n13 != 0 ? null : string8;
        n13 = n12 & 0x800;
        String string16 = n13 != 0 ? null : string9;
        n13 = n12 & 0x1000;
        long l12 = n13 != 0 ? l10 : l9;
        String string17 = (n12 &= 0x2000) != 0 ? null : string10;
        this(string2, string3, n14, n15, n16, l11, string11, string12, string13, string14, string15, string16, l12, string17);
    }

    public static /* synthetic */ ShortTvInnerPlayBean copy$default(ShortTvInnerPlayBean shortTvInnerPlayBean, String string2, String string3, int n8, int n9, int n10, long l8, String string4, String string5, String string6, String string7, String string8, String string9, long l9, String string10, int n11, Object object) {
        ShortTvInnerPlayBean shortTvInnerPlayBean2 = shortTvInnerPlayBean;
        int n12 = n11;
        int n13 = n11 & 1;
        String string11 = n13 != 0 ? shortTvInnerPlayBean.subjectId : string2;
        int n14 = n12 & 2;
        String string12 = n14 != 0 ? shortTvInnerPlayBean2.id : string3;
        int n15 = n12 & 4;
        n15 = n15 != 0 ? shortTvInnerPlayBean2.ep : n8;
        int n16 = n12 & 8;
        n16 = n16 != 0 ? shortTvInnerPlayBean2.se : n9;
        int n17 = n12 & 0x10;
        n17 = n17 != 0 ? shortTvInnerPlayBean2.totalEp : n10;
        int n18 = n12 & 0x20;
        long l10 = n18 != 0 ? shortTvInnerPlayBean2.progress : l8;
        int n19 = n12 & 0x40;
        String string13 = n19 != 0 ? shortTvInnerPlayBean2.title : string4;
        int n20 = n12 & 0x80;
        String string14 = n20 != 0 ? shortTvInnerPlayBean2.description : string5;
        int n21 = n12 & 0x100;
        String string15 = n21 != 0 ? shortTvInnerPlayBean2.coverUrl : string6;
        int n22 = n12 & 0x200;
        String string16 = n22 != 0 ? shortTvInnerPlayBean2.thumbnail : string7;
        int n23 = n12 & 0x400;
        String string17 = n23 != 0 ? shortTvInnerPlayBean2.videoId : string8;
        int n24 = n12 & 0x800;
        String string18 = n24 != 0 ? shortTvInnerPlayBean2.videoUrl : string9;
        int n25 = n12 & 0x1000;
        string9 = string18;
        long l11 = n25 != 0 ? shortTvInnerPlayBean2.timeStamp : l9;
        String string19 = (n12 &= 0x2000) != 0 ? shortTvInnerPlayBean2.subtitleSelectId : string10;
        string2 = string11;
        string3 = string12;
        n8 = n15;
        n9 = n16;
        n10 = n17;
        l8 = l10;
        string4 = string13;
        string5 = string14;
        string6 = string15;
        string7 = string16;
        string8 = string17;
        l9 = l11;
        string10 = string19;
        return shortTvInnerPlayBean.copy(string11, string12, n15, n16, n17, l10, string13, string14, string15, string16, string17, string9, l11, string19);
    }

    public final String component1() {
        return this.subjectId;
    }

    public final String component10() {
        return this.thumbnail;
    }

    public final String component11() {
        return this.videoId;
    }

    public final String component12() {
        return this.videoUrl;
    }

    public final long component13() {
        return this.timeStamp;
    }

    public final String component14() {
        return this.subtitleSelectId;
    }

    public final String component2() {
        return this.id;
    }

    public final int component3() {
        return this.ep;
    }

    public final int component4() {
        return this.se;
    }

    public final int component5() {
        return this.totalEp;
    }

    public final long component6() {
        return this.progress;
    }

    public final String component7() {
        return this.title;
    }

    public final String component8() {
        return this.description;
    }

    public final String component9() {
        return this.coverUrl;
    }

    public final ShortTvInnerPlayBean copy(String string2, String string3, int n8, int n9, int n10, long l8, String string4, String string5, String string6, String string7, String string8, String string9, long l9, String string10) {
        Intrinsics.h(string2, "subjectId");
        Intrinsics.h(string3, "id");
        ShortTvInnerPlayBean shortTvInnerPlayBean = new ShortTvInnerPlayBean(string2, string3, n8, n9, n10, l8, string4, string5, string6, string7, string8, string9, l9, string10);
        return shortTvInnerPlayBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof ShortTvInnerPlayBean;
        if (n8 == 0) {
            return false;
        }
        object = (ShortTvInnerPlayBean)object;
        String string2 = this.subjectId;
        String string3 = ((ShortTvInnerPlayBean)object).subjectId;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.id;
        string3 = ((ShortTvInnerPlayBean)object).id;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.ep;
        int n9 = ((ShortTvInnerPlayBean)object).ep;
        if (n8 != n9) {
            return false;
        }
        n8 = this.se;
        n9 = ((ShortTvInnerPlayBean)object).se;
        if (n8 != n9) {
            return false;
        }
        n8 = this.totalEp;
        n9 = ((ShortTvInnerPlayBean)object).totalEp;
        if (n8 != n9) {
            return false;
        }
        long l8 = this.progress;
        long l9 = ((ShortTvInnerPlayBean)object).progress;
        long l10 = l8 - l9;
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8 != 0) {
            return false;
        }
        string2 = this.title;
        string3 = ((ShortTvInnerPlayBean)object).title;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.description;
        string3 = ((ShortTvInnerPlayBean)object).description;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.coverUrl;
        string3 = ((ShortTvInnerPlayBean)object).coverUrl;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.thumbnail;
        string3 = ((ShortTvInnerPlayBean)object).thumbnail;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.videoId;
        string3 = ((ShortTvInnerPlayBean)object).videoId;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.videoUrl;
        string3 = ((ShortTvInnerPlayBean)object).videoUrl;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        l8 = this.timeStamp;
        l9 = ((ShortTvInnerPlayBean)object).timeStamp;
        long l11 = l8 - l9;
        n8 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (n8 != 0) {
            return false;
        }
        string2 = this.subtitleSelectId;
        object = ((ShortTvInnerPlayBean)object).subtitleSelectId;
        boolean bl2 = Intrinsics.c(string2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getEp() {
        return this.ep;
    }

    public final String getId() {
        return this.id;
    }

    public final long getProgress() {
        return this.progress;
    }

    public final int getSe() {
        return this.se;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final String getSubtitleSelectId() {
        return this.subtitleSelectId;
    }

    public final String getThumbnail() {
        return this.thumbnail;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getTotalEp() {
        return this.totalEp;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public int hashCode() {
        String string2 = this.subjectId;
        int n8 = string2.hashCode() * 31;
        int n9 = this.id.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.ep;
        n8 = (n8 + n9) * 31;
        n9 = this.se;
        n8 = (n8 + n9) * 31;
        n9 = this.totalEp;
        n8 = (n8 + n9) * 31;
        long l8 = this.progress;
        n9 = s.a(l8);
        n8 = (n8 + n9) * 31;
        String string3 = this.title;
        int n10 = 0;
        if (string3 == null) {
            n9 = 0;
            string3 = null;
        } else {
            n9 = string3.hashCode();
        }
        n8 = (n8 + n9) * 31;
        string3 = this.description;
        if (string3 == null) {
            n9 = 0;
            string3 = null;
        } else {
            n9 = string3.hashCode();
        }
        n8 = (n8 + n9) * 31;
        string3 = this.coverUrl;
        if (string3 == null) {
            n9 = 0;
            string3 = null;
        } else {
            n9 = string3.hashCode();
        }
        n8 = (n8 + n9) * 31;
        string3 = this.thumbnail;
        if (string3 == null) {
            n9 = 0;
            string3 = null;
        } else {
            n9 = string3.hashCode();
        }
        n8 = (n8 + n9) * 31;
        string3 = this.videoId;
        if (string3 == null) {
            n9 = 0;
            string3 = null;
        } else {
            n9 = string3.hashCode();
        }
        n8 = (n8 + n9) * 31;
        string3 = this.videoUrl;
        if (string3 == null) {
            n9 = 0;
            string3 = null;
        } else {
            n9 = string3.hashCode();
        }
        n8 = (n8 + n9) * 31;
        long l9 = this.timeStamp;
        n9 = s.a(l9);
        n8 = (n8 + n9) * 31;
        string3 = this.subtitleSelectId;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        return n8 + n10;
    }

    public String toString() {
        String string2 = this.subjectId;
        String string3 = this.id;
        int n8 = this.ep;
        int n9 = this.se;
        int n10 = this.totalEp;
        long l8 = this.progress;
        String string4 = this.title;
        String string5 = this.description;
        String string6 = this.coverUrl;
        String string7 = this.thumbnail;
        String string8 = this.videoId;
        String string9 = this.videoUrl;
        long l9 = this.timeStamp;
        String string10 = this.subtitleSelectId;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ShortTvInnerPlayBean(subjectId=");
        stringBuilder.append(string2);
        stringBuilder.append(", id=");
        stringBuilder.append(string3);
        stringBuilder.append(", ep=");
        stringBuilder.append(n8);
        stringBuilder.append(", se=");
        stringBuilder.append(n9);
        stringBuilder.append(", totalEp=");
        stringBuilder.append(n10);
        stringBuilder.append(", progress=");
        stringBuilder.append(l8);
        stringBuilder.append(", title=");
        stringBuilder.append(string4);
        stringBuilder.append(", description=");
        stringBuilder.append(string5);
        stringBuilder.append(", coverUrl=");
        stringBuilder.append(string6);
        stringBuilder.append(", thumbnail=");
        stringBuilder.append(string7);
        stringBuilder.append(", videoId=");
        stringBuilder.append(string8);
        stringBuilder.append(", videoUrl=");
        stringBuilder.append(string9);
        stringBuilder.append(", timeStamp=");
        stringBuilder.append(l9);
        stringBuilder.append(", subtitleSelectId=");
        stringBuilder.append(string10);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

