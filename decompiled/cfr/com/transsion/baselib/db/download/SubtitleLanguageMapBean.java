/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.download;

import androidx.compose.foundation.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SubtitleLanguageMapBean {
    private boolean inSearch;
    private String lan;
    private String lanIOS3;
    private String lanName;

    public SubtitleLanguageMapBean(String string2, String string3, String string4, boolean bl) {
        Intrinsics.h(string2, "lan");
        Intrinsics.h(string4, "lanName");
        this.lan = string2;
        this.lanIOS3 = string3;
        this.lanName = string4;
        this.inSearch = bl;
    }

    public /* synthetic */ SubtitleLanguageMapBean(String string2, String string3, String string4, boolean bl, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 2;
        if (n9 != 0) {
            string3 = "";
        }
        if ((n8 &= 8) != 0) {
            bl = false;
        }
        this(string2, string3, string4, bl);
    }

    public static /* synthetic */ SubtitleLanguageMapBean copy$default(SubtitleLanguageMapBean subtitleLanguageMapBean, String string2, String string3, String string4, boolean bl, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = subtitleLanguageMapBean.lan;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = subtitleLanguageMapBean.lanIOS3;
        }
        if ((n9 = n8 & 4) != 0) {
            string4 = subtitleLanguageMapBean.lanName;
        }
        if ((n8 &= 8) != 0) {
            bl = subtitleLanguageMapBean.inSearch;
        }
        return subtitleLanguageMapBean.copy(string2, string3, string4, bl);
    }

    public final String component1() {
        return this.lan;
    }

    public final String component2() {
        return this.lanIOS3;
    }

    public final String component3() {
        return this.lanName;
    }

    public final boolean component4() {
        return this.inSearch;
    }

    public final SubtitleLanguageMapBean copy(String string2, String string3, String string4, boolean bl) {
        Intrinsics.h(string2, "lan");
        Intrinsics.h(string4, "lanName");
        SubtitleLanguageMapBean subtitleLanguageMapBean = new SubtitleLanguageMapBean(string2, string3, string4, bl);
        return subtitleLanguageMapBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SubtitleLanguageMapBean;
        if (!bl2) {
            return false;
        }
        object = (SubtitleLanguageMapBean)object;
        String string2 = this.lan;
        String string3 = ((SubtitleLanguageMapBean)object).lan;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.lanIOS3;
        string3 = ((SubtitleLanguageMapBean)object).lanIOS3;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.lanName;
        string3 = ((SubtitleLanguageMapBean)object).lanName;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        bl2 = this.inSearch;
        boolean bl3 = ((SubtitleLanguageMapBean)object).inSearch;
        if (bl2 != bl3) {
            return false;
        }
        return bl;
    }

    public final boolean getInSearch() {
        return this.inSearch;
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

    public final String getLanIOS3() {
        return this.lanIOS3;
    }

    public final String getLanName() {
        return this.lanName;
    }

    public int hashCode() {
        int n8;
        String string2 = this.lan;
        int n9 = string2.hashCode() * 31;
        String string3 = this.lanIOS3;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = this.lanName.hashCode();
        n9 = (n9 + n8) * 31;
        n8 = e.a(this.inSearch);
        return n9 + n8;
    }

    public final void setInSearch(boolean bl) {
        this.inSearch = bl;
    }

    public final void setLan(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.lan = string2;
    }

    public final void setLanIOS3(String string2) {
        this.lanIOS3 = string2;
    }

    public final void setLanName(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.lanName = string2;
    }

    public String toString() {
        String string2 = this.lan;
        String string3 = this.lanIOS3;
        String string4 = this.lanName;
        boolean bl = this.inSearch;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SubtitleLanguageMapBean(lan=");
        stringBuilder.append(string2);
        stringBuilder.append(", lanIOS3=");
        stringBuilder.append(string3);
        stringBuilder.append(", lanName=");
        stringBuilder.append(string4);
        stringBuilder.append(", inSearch=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

