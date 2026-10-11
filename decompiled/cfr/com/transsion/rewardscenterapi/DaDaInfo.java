/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenterapi;

import androidx.compose.foundation.e;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class DaDaInfo
implements Serializable {
    private final boolean isSetDefault;

    public DaDaInfo() {
        this(false, 1, null);
    }

    public DaDaInfo(boolean bl) {
        this.isSetDefault = bl;
    }

    public /* synthetic */ DaDaInfo(boolean bl, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        this(bl);
    }

    public static /* synthetic */ DaDaInfo copy$default(DaDaInfo daDaInfo, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = daDaInfo.isSetDefault;
        }
        return daDaInfo.copy(bl);
    }

    public final boolean component1() {
        return this.isSetDefault;
    }

    public final DaDaInfo copy(boolean bl) {
        DaDaInfo daDaInfo = new DaDaInfo(bl);
        return daDaInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof DaDaInfo;
        if (!bl2) {
            return false;
        }
        object = (DaDaInfo)object;
        bl2 = this.isSetDefault;
        boolean bl3 = ((DaDaInfo)object).isSetDefault;
        if (bl2 != bl3) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        return e.a(this.isSetDefault);
    }

    public final boolean isSetDefault() {
        return this.isSetDefault;
    }

    public String toString() {
        boolean bl = this.isSetDefault;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DaDaInfo(isSetDefault=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

