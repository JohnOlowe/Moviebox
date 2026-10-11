/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class MeItemInfo
implements Serializable {
    private Object data;
    private int type;

    public MeItemInfo(int n8, Object object) {
        this.type = n8;
        this.data = object;
    }

    public static /* synthetic */ MeItemInfo copy$default(MeItemInfo meItemInfo, int n8, Object object, int n9, Object object2) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = meItemInfo.type;
        }
        if ((n9 &= 2) != 0) {
            object = meItemInfo.data;
        }
        return meItemInfo.copy(n8, object);
    }

    public final int component1() {
        return this.type;
    }

    public final Object component2() {
        return this.data;
    }

    public final MeItemInfo copy(int n8, Object object) {
        MeItemInfo meItemInfo = new MeItemInfo(n8, object);
        return meItemInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof MeItemInfo;
        if (n8 == 0) {
            return false;
        }
        object = (MeItemInfo)object;
        n8 = this.type;
        int n9 = ((MeItemInfo)object).type;
        if (n8 != n9) {
            return false;
        }
        Object object2 = this.data;
        object = ((MeItemInfo)object).data;
        boolean bl2 = Intrinsics.c(object2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final Object getData() {
        return this.data;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int n8;
        int n9 = this.type * 31;
        Object object = this.data;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        return n9 + n8;
    }

    public final void setData(Object object) {
        this.data = object;
    }

    public final void setType(int n8) {
        this.type = n8;
    }

    public String toString() {
        int n8 = this.type;
        Object object = this.data;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MeItemInfo(type=");
        stringBuilder.append(n8);
        stringBuilder.append(", data=");
        stringBuilder.append(object);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

