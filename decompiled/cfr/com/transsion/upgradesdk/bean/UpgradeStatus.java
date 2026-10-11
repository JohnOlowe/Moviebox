/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upgradesdk.bean;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UpgradeStatus
implements Serializable {
    private final int code;
    private final Integer data;
    private final String message;

    public UpgradeStatus(int n8, Integer n9, String string2) {
        Intrinsics.h(string2, "message");
        this.code = n8;
        this.data = n9;
        this.message = string2;
    }

    public /* synthetic */ UpgradeStatus(int n8, Integer n9, String string2, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n10 &= 2) != 0) {
            n9 = null;
        }
        this(n8, n9, string2);
    }

    public static /* synthetic */ UpgradeStatus copy$default(UpgradeStatus upgradeStatus, int n8, Integer n9, String string2, int n10, Object object) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            n8 = upgradeStatus.code;
        }
        if ((n11 = n10 & 2) != 0) {
            n9 = upgradeStatus.data;
        }
        if ((n10 &= 4) != 0) {
            string2 = upgradeStatus.message;
        }
        return upgradeStatus.copy(n8, n9, string2);
    }

    public final int component1() {
        return this.code;
    }

    public final Integer component2() {
        return this.data;
    }

    public final String component3() {
        return this.message;
    }

    public final UpgradeStatus copy(int n8, Integer n9, String string2) {
        Intrinsics.h(string2, "message");
        UpgradeStatus upgradeStatus = new UpgradeStatus(n8, n9, string2);
        return upgradeStatus;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof UpgradeStatus;
        if (n8 == 0) {
            return false;
        }
        object = (UpgradeStatus)object;
        n8 = this.code;
        int n9 = ((UpgradeStatus)object).code;
        if (n8 != n9) {
            return false;
        }
        Object object2 = this.data;
        Integer n10 = ((UpgradeStatus)object).data;
        n8 = Intrinsics.c(object2, n10) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.message;
        object = ((UpgradeStatus)object).message;
        boolean bl2 = Intrinsics.c(object2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final int getCode() {
        return this.code;
    }

    public final Integer getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        int n8;
        int n9 = this.code * 31;
        Integer n10 = this.data;
        if (n10 == null) {
            n8 = 0;
            n10 = null;
        } else {
            n8 = ((Object)n10).hashCode();
        }
        n9 = (n9 + n8) * 31;
        return this.message.hashCode() + n9;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder("UpgradeStatus(code=");
        int n8 = this.code;
        stringBuilder.append(n8);
        stringBuilder.append(", data=");
        Object object = this.data;
        stringBuilder.append(object);
        stringBuilder.append(", message=");
        object = this.message;
        stringBuilder.append((String)object);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }
}

