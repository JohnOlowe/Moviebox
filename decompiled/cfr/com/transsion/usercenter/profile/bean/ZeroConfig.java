/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import androidx.compose.foundation.e;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ZeroConfig
implements Serializable {
    private boolean enable;
    private String urlPath;

    public ZeroConfig(boolean bl, String string2) {
        this.enable = bl;
        this.urlPath = string2;
    }

    public /* synthetic */ ZeroConfig(boolean bl, String string2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        this(bl, string2);
    }

    public static /* synthetic */ ZeroConfig copy$default(ZeroConfig zeroConfig, boolean bl, String string2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            bl = zeroConfig.enable;
        }
        if ((n8 &= 2) != 0) {
            string2 = zeroConfig.urlPath;
        }
        return zeroConfig.copy(bl, string2);
    }

    public final boolean component1() {
        return this.enable;
    }

    public final String component2() {
        return this.urlPath;
    }

    public final ZeroConfig copy(boolean bl, String string2) {
        ZeroConfig zeroConfig = new ZeroConfig(bl, string2);
        return zeroConfig;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ZeroConfig;
        if (!bl2) {
            return false;
        }
        object = (ZeroConfig)object;
        bl2 = this.enable;
        boolean bl3 = ((ZeroConfig)object).enable;
        if (bl2 != bl3) {
            return false;
        }
        String string2 = this.urlPath;
        object = ((ZeroConfig)object).urlPath;
        boolean bl4 = Intrinsics.c(string2, object);
        if (!bl4) {
            return false;
        }
        return bl;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final String getUrlPath() {
        return this.urlPath;
    }

    public int hashCode() {
        int n8;
        int n9 = e.a(this.enable) * 31;
        String string2 = this.urlPath;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        return n9 + n8;
    }

    public final void setEnable(boolean bl) {
        this.enable = bl;
    }

    public final void setUrlPath(String string2) {
        this.urlPath = string2;
    }

    public String toString() {
        boolean bl = this.enable;
        String string2 = this.urlPath;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ZeroConfig(enable=");
        stringBuilder.append(bl);
        stringBuilder.append(", urlPath=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

