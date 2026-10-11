/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class MemberRemindData
implements Serializable {
    private final Integer maxDaily;
    private final String remindUnit;
    private final Integer remindValue;
    private final String type;

    public MemberRemindData() {
        this(null, null, null, null, 15, null);
    }

    public MemberRemindData(String string2, Integer n8, String string3, Integer n9) {
        this.type = string2;
        this.remindValue = n8;
        this.remindUnit = string3;
        this.maxDaily = n9;
    }

    public /* synthetic */ MemberRemindData(String string2, Integer n8, String string3, Integer n9, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            string2 = null;
        }
        if ((n11 = n10 & 2) != 0) {
            n8 = null;
        }
        if ((n11 = n10 & 4) != 0) {
            string3 = null;
        }
        if ((n10 &= 8) != 0) {
            n9 = null;
        }
        this(string2, n8, string3, n9);
    }

    public static /* synthetic */ MemberRemindData copy$default(MemberRemindData memberRemindData, String string2, Integer n8, String string3, Integer n9, int n10, Object object) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            string2 = memberRemindData.type;
        }
        if ((n11 = n10 & 2) != 0) {
            n8 = memberRemindData.remindValue;
        }
        if ((n11 = n10 & 4) != 0) {
            string3 = memberRemindData.remindUnit;
        }
        if ((n10 &= 8) != 0) {
            n9 = memberRemindData.maxDaily;
        }
        return memberRemindData.copy(string2, n8, string3, n9);
    }

    public final String component1() {
        return this.type;
    }

    public final Integer component2() {
        return this.remindValue;
    }

    public final String component3() {
        return this.remindUnit;
    }

    public final Integer component4() {
        return this.maxDaily;
    }

    public final MemberRemindData copy(String string2, Integer n8, String string3, Integer n9) {
        MemberRemindData memberRemindData = new MemberRemindData(string2, n8, string3, n9);
        return memberRemindData;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MemberRemindData;
        if (!bl2) {
            return false;
        }
        object = (MemberRemindData)object;
        Object object2 = this.type;
        Object object3 = ((MemberRemindData)object).type;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.remindValue;
        object3 = ((MemberRemindData)object).remindValue;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.remindUnit;
        object3 = ((MemberRemindData)object).remindUnit;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.maxDaily;
        object = ((MemberRemindData)object).maxDaily;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Integer getMaxDaily() {
        return this.maxDaily;
    }

    public final String getRemindUnit() {
        return this.remindUnit;
    }

    public final Integer getRemindValue() {
        return this.remindValue;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.type;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.remindValue;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.remindUnit;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.maxDaily;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.type;
        Integer n8 = this.remindValue;
        String string3 = this.remindUnit;
        Integer n9 = this.maxDaily;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MemberRemindData(type=");
        stringBuilder.append(string2);
        stringBuilder.append(", remindValue=");
        stringBuilder.append(n8);
        stringBuilder.append(", remindUnit=");
        stringBuilder.append(string3);
        stringBuilder.append(", maxDaily=");
        stringBuilder.append(n9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

