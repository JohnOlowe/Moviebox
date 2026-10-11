/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenterapi;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PhoneInfo
implements Serializable {
    private final String countryCode;
    private final String countryNo;
    private final String number;

    public PhoneInfo() {
        this(null, null, null, 7, null);
    }

    public PhoneInfo(String string2, String string3, String string4) {
        this.countryNo = string2;
        this.number = string3;
        this.countryCode = string4;
    }

    public /* synthetic */ PhoneInfo(String string2, String string3, String string4, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = null;
        }
        if ((n8 &= 4) != 0) {
            string4 = null;
        }
        this(string2, string3, string4);
    }

    public static /* synthetic */ PhoneInfo copy$default(PhoneInfo phoneInfo, String string2, String string3, String string4, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = phoneInfo.countryNo;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = phoneInfo.number;
        }
        if ((n8 &= 4) != 0) {
            string4 = phoneInfo.countryCode;
        }
        return phoneInfo.copy(string2, string3, string4);
    }

    public final String component1() {
        return this.countryNo;
    }

    public final String component2() {
        return this.number;
    }

    public final String component3() {
        return this.countryCode;
    }

    public final PhoneInfo copy(String string2, String string3, String string4) {
        PhoneInfo phoneInfo = new PhoneInfo(string2, string3, string4);
        return phoneInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof PhoneInfo;
        if (!bl2) {
            return false;
        }
        object = (PhoneInfo)object;
        String string2 = this.countryNo;
        String string3 = ((PhoneInfo)object).countryNo;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.number;
        string3 = ((PhoneInfo)object).number;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.countryCode;
        object = ((PhoneInfo)object).countryCode;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getCountryNo() {
        return this.countryNo;
    }

    public final String getNumber() {
        return this.number;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.countryNo;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        String string3 = this.number;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.countryCode;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.countryNo;
        String string3 = this.number;
        String string4 = this.countryCode;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PhoneInfo(countryNo=");
        stringBuilder.append(string2);
        stringBuilder.append(", number=");
        stringBuilder.append(string3);
        stringBuilder.append(", countryCode=");
        stringBuilder.append(string4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

