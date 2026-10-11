/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PremiumConsumeRequestBean {
    private final Integer count;
    private final String entitlementKey;
    private final String entitlementProperty;
    private final String subjectId;

    public PremiumConsumeRequestBean() {
        this(null, null, null, null, 15, null);
    }

    public PremiumConsumeRequestBean(String string2, String string3, String string4, Integer n8) {
        this.entitlementKey = string2;
        this.entitlementProperty = string3;
        this.subjectId = string4;
        this.count = n8;
    }

    public /* synthetic */ PremiumConsumeRequestBean(String string2, String string3, String string4, Integer n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            string2 = null;
        }
        if ((n10 = n9 & 2) != 0) {
            string3 = null;
        }
        if ((n10 = n9 & 4) != 0) {
            string4 = null;
        }
        if ((n9 &= 8) != 0) {
            n8 = null;
        }
        this(string2, string3, string4, n8);
    }

    public static /* synthetic */ PremiumConsumeRequestBean copy$default(PremiumConsumeRequestBean premiumConsumeRequestBean, String string2, String string3, String string4, Integer n8, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            string2 = premiumConsumeRequestBean.entitlementKey;
        }
        if ((n10 = n9 & 2) != 0) {
            string3 = premiumConsumeRequestBean.entitlementProperty;
        }
        if ((n10 = n9 & 4) != 0) {
            string4 = premiumConsumeRequestBean.subjectId;
        }
        if ((n9 &= 8) != 0) {
            n8 = premiumConsumeRequestBean.count;
        }
        return premiumConsumeRequestBean.copy(string2, string3, string4, n8);
    }

    public final String component1() {
        return this.entitlementKey;
    }

    public final String component2() {
        return this.entitlementProperty;
    }

    public final String component3() {
        return this.subjectId;
    }

    public final Integer component4() {
        return this.count;
    }

    public final PremiumConsumeRequestBean copy(String string2, String string3, String string4, Integer n8) {
        PremiumConsumeRequestBean premiumConsumeRequestBean = new PremiumConsumeRequestBean(string2, string3, string4, n8);
        return premiumConsumeRequestBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof PremiumConsumeRequestBean;
        if (!bl2) {
            return false;
        }
        object = (PremiumConsumeRequestBean)object;
        Object object2 = this.entitlementKey;
        String string2 = ((PremiumConsumeRequestBean)object).entitlementKey;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.entitlementProperty;
        string2 = ((PremiumConsumeRequestBean)object).entitlementProperty;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.subjectId;
        string2 = ((PremiumConsumeRequestBean)object).subjectId;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.count;
        object = ((PremiumConsumeRequestBean)object).count;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Integer getCount() {
        return this.count;
    }

    public final String getEntitlementKey() {
        return this.entitlementKey;
    }

    public final String getEntitlementProperty() {
        return this.entitlementProperty;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.entitlementKey;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.entitlementProperty;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.subjectId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.count;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.entitlementKey;
        String string3 = this.entitlementProperty;
        String string4 = this.subjectId;
        Integer n8 = this.count;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PremiumConsumeRequestBean(entitlementKey=");
        stringBuilder.append(string2);
        stringBuilder.append(", entitlementProperty=");
        stringBuilder.append(string3);
        stringBuilder.append(", subjectId=");
        stringBuilder.append(string4);
        stringBuilder.append(", count=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

