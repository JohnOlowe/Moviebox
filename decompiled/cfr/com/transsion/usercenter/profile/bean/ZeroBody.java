/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ZeroBody
implements Serializable {
    private String countryIso;
    private String gaid;
    private int limit;
    private String mobile;
    private String mvboxId;
    private String timezone;
    private String utmSource;

    public ZeroBody(String string2, String string3, String string4, String string5, String string6, int n8, String string7) {
        Intrinsics.h(string2, "countryIso");
        Intrinsics.h(string7, "utmSource");
        this.countryIso = string2;
        this.mobile = string3;
        this.mvboxId = string4;
        this.gaid = string5;
        this.timezone = string6;
        this.limit = n8;
        this.utmSource = string7;
    }

    public /* synthetic */ ZeroBody(String string2, String string3, String string4, String string5, String string6, int n8, String string7, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        String string8;
        int n10 = n9 & 0x20;
        int n11 = n10 != 0 ? (n10 = 1) : n8;
        n10 = n9 & 0x40;
        String string9 = n10 != 0 ? (string8 = "mb") : string7;
        this(string2, string3, string4, string5, string6, n11, string9);
    }

    public static /* synthetic */ ZeroBody copy$default(ZeroBody zeroBody, String string2, String object, String string3, String object2, String string4, int n8, String string5, int n9, Object object3) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            string2 = zeroBody.countryIso;
        }
        if ((n10 = n9 & 2) != 0) {
            object = zeroBody.mobile;
        }
        object3 = object;
        int n11 = n9 & 4;
        if (n11 != 0) {
            string3 = zeroBody.mvboxId;
        }
        String string6 = string3;
        n11 = n9 & 8;
        if (n11 != 0) {
            object2 = zeroBody.gaid;
        }
        String string7 = object2;
        n11 = n9 & 0x10;
        if (n11 != 0) {
            string4 = zeroBody.timezone;
        }
        String string8 = string4;
        n11 = n9 & 0x20;
        if (n11 != 0) {
            n8 = zeroBody.limit;
        }
        int n12 = n8;
        n11 = n9 & 0x40;
        if (n11 != 0) {
            string5 = zeroBody.utmSource;
        }
        String string9 = string5;
        object = zeroBody;
        string3 = string2;
        object2 = object3;
        string4 = string6;
        string5 = string8;
        n9 = n12;
        object3 = string9;
        return zeroBody.copy(string2, (String)object2, string6, string7, string8, n12, string9);
    }

    public final String component1() {
        return this.countryIso;
    }

    public final String component2() {
        return this.mobile;
    }

    public final String component3() {
        return this.mvboxId;
    }

    public final String component4() {
        return this.gaid;
    }

    public final String component5() {
        return this.timezone;
    }

    public final int component6() {
        return this.limit;
    }

    public final String component7() {
        return this.utmSource;
    }

    public final ZeroBody copy(String string2, String string3, String string4, String string5, String string6, int n8, String string7) {
        Intrinsics.h(string2, "countryIso");
        Intrinsics.h(string7, "utmSource");
        ZeroBody zeroBody = new ZeroBody(string2, string3, string4, string5, string6, n8, string7);
        return zeroBody;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof ZeroBody;
        if (n8 == 0) {
            return false;
        }
        object = (ZeroBody)object;
        String string2 = this.countryIso;
        String string3 = ((ZeroBody)object).countryIso;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.mobile;
        string3 = ((ZeroBody)object).mobile;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.mvboxId;
        string3 = ((ZeroBody)object).mvboxId;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.gaid;
        string3 = ((ZeroBody)object).gaid;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.timezone;
        string3 = ((ZeroBody)object).timezone;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.limit;
        int n9 = ((ZeroBody)object).limit;
        if (n8 != n9) {
            return false;
        }
        string2 = this.utmSource;
        object = ((ZeroBody)object).utmSource;
        boolean bl2 = Intrinsics.c(string2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final String getCountryIso() {
        return this.countryIso;
    }

    public final String getGaid() {
        return this.gaid;
    }

    public final int getLimit() {
        return this.limit;
    }

    public final String getMobile() {
        return this.mobile;
    }

    public final String getMvboxId() {
        return this.mvboxId;
    }

    public final String getTimezone() {
        return this.timezone;
    }

    public final String getUtmSource() {
        return this.utmSource;
    }

    public int hashCode() {
        int n8;
        String string2 = this.countryIso;
        int n9 = string2.hashCode() * 31;
        String string3 = this.mobile;
        int n10 = 0;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.mvboxId;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.gaid;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.timezone;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        n9 = (n9 + n10) * 31;
        n8 = this.limit;
        n9 = (n9 + n8) * 31;
        n8 = this.utmSource.hashCode();
        return n9 + n8;
    }

    public final void setCountryIso(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.countryIso = string2;
    }

    public final void setGaid(String string2) {
        this.gaid = string2;
    }

    public final void setLimit(int n8) {
        this.limit = n8;
    }

    public final void setMobile(String string2) {
        this.mobile = string2;
    }

    public final void setMvboxId(String string2) {
        this.mvboxId = string2;
    }

    public final void setTimezone(String string2) {
        this.timezone = string2;
    }

    public final void setUtmSource(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.utmSource = string2;
    }

    public String toString() {
        String string2 = this.countryIso;
        String string3 = this.mobile;
        String string4 = this.mvboxId;
        String string5 = this.gaid;
        String string6 = this.timezone;
        int n8 = this.limit;
        String string7 = this.utmSource;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ZeroBody(countryIso=");
        stringBuilder.append(string2);
        stringBuilder.append(", mobile=");
        stringBuilder.append(string3);
        stringBuilder.append(", mvboxId=");
        stringBuilder.append(string4);
        stringBuilder.append(", gaid=");
        stringBuilder.append(string5);
        stringBuilder.append(", timezone=");
        stringBuilder.append(string6);
        stringBuilder.append(", limit=");
        stringBuilder.append(n8);
        stringBuilder.append(", utmSource=");
        stringBuilder.append(string7);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

