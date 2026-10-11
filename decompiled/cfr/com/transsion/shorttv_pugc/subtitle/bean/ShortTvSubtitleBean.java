/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.subtitle.bean;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvSubtitleBean
implements Serializable {
    private final int ep;
    private String id;
    private int se;
    private final String subjectId;
    private String videoId;

    public ShortTvSubtitleBean(String string2, String string3, int n8, int n9, String string4) {
        Intrinsics.h(string2, "subjectId");
        this.subjectId = string2;
        this.id = string3;
        this.ep = n8;
        this.se = n9;
        this.videoId = string4;
    }

    public /* synthetic */ ShortTvSubtitleBean(String string2, String string3, int n8, int n9, String string4, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        int n11 = n10 & 2;
        String string5 = n11 != 0 ? null : string3;
        int n12 = n10 & 8;
        if (n12 != 0) {
            n9 = 0;
        }
        int n13 = n9;
        n12 = n10 & 0x10;
        String string6 = n12 != 0 ? null : string4;
        this(string2, string5, n8, n13, string6);
    }

    public static /* synthetic */ ShortTvSubtitleBean copy$default(ShortTvSubtitleBean shortTvSubtitleBean, String string2, String object, int n8, int n9, String string3, int n10, Object object2) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            string2 = shortTvSubtitleBean.subjectId;
        }
        if ((n11 = n10 & 2) != 0) {
            object = shortTvSubtitleBean.id;
        }
        object2 = object;
        int n12 = n10 & 4;
        if (n12 != 0) {
            n8 = shortTvSubtitleBean.ep;
        }
        int n13 = n8;
        n12 = n10 & 8;
        if (n12 != 0) {
            n9 = shortTvSubtitleBean.se;
        }
        int n14 = n9;
        n12 = n10 & 0x10;
        if (n12 != 0) {
            string3 = shortTvSubtitleBean.videoId;
        }
        object = shortTvSubtitleBean;
        Object object3 = object2;
        n10 = n14;
        object2 = string3;
        return shortTvSubtitleBean.copy(string2, (String)object3, n13, n14, string3);
    }

    public final String component1() {
        return this.subjectId;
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

    public final String component5() {
        return this.videoId;
    }

    public final ShortTvSubtitleBean copy(String string2, String string3, int n8, int n9, String string4) {
        Intrinsics.h(string2, "subjectId");
        ShortTvSubtitleBean shortTvSubtitleBean = new ShortTvSubtitleBean(string2, string3, n8, n9, string4);
        return shortTvSubtitleBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof ShortTvSubtitleBean;
        if (n8 == 0) {
            return false;
        }
        object = (ShortTvSubtitleBean)object;
        String string2 = this.subjectId;
        String string3 = ((ShortTvSubtitleBean)object).subjectId;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.id;
        string3 = ((ShortTvSubtitleBean)object).id;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.ep;
        int n9 = ((ShortTvSubtitleBean)object).ep;
        if (n8 != n9) {
            return false;
        }
        n8 = this.se;
        n9 = ((ShortTvSubtitleBean)object).se;
        if (n8 != n9) {
            return false;
        }
        string2 = this.videoId;
        object = ((ShortTvSubtitleBean)object).videoId;
        boolean bl2 = Intrinsics.c(string2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final int getEp() {
        return this.ep;
    }

    public final String getId() {
        return this.id;
    }

    public final int getSe() {
        return this.se;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public int hashCode() {
        int n8;
        String string2 = this.subjectId;
        int n9 = string2.hashCode() * 31;
        String string3 = this.id;
        int n10 = 0;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = this.ep;
        n9 = (n9 + n8) * 31;
        n8 = this.se;
        n9 = (n9 + n8) * 31;
        string3 = this.videoId;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        return n9 + n10;
    }

    public final void setId(String string2) {
        this.id = string2;
    }

    public final void setSe(int n8) {
        this.se = n8;
    }

    public final void setVideoId(String string2) {
        this.videoId = string2;
    }

    public String toString() {
        String string2 = this.subjectId;
        String string3 = this.id;
        int n8 = this.ep;
        int n9 = this.se;
        String string4 = this.videoId;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ShortTvSubtitleBean(subjectId=");
        stringBuilder.append(string2);
        stringBuilder.append(", id=");
        stringBuilder.append(string3);
        stringBuilder.append(", ep=");
        stringBuilder.append(n8);
        stringBuilder.append(", se=");
        stringBuilder.append(n9);
        stringBuilder.append(", videoId=");
        stringBuilder.append(string4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

