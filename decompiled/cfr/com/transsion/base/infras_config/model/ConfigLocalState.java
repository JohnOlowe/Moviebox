/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.base.infras_config.model;

import com.transsion.base.infras_config.model.InfrasSourceType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ConfigLocalState {
    private final String curVersion;
    private final InfrasSourceType sourceType;

    public ConfigLocalState(InfrasSourceType infrasSourceType, String string2) {
        Intrinsics.h((Object)infrasSourceType, "sourceType");
        this.sourceType = infrasSourceType;
        this.curVersion = string2;
    }

    public /* synthetic */ ConfigLocalState(InfrasSourceType infrasSourceType, String string2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            string2 = null;
        }
        this(infrasSourceType, string2);
    }

    public static /* synthetic */ ConfigLocalState copy$default(ConfigLocalState configLocalState, InfrasSourceType infrasSourceType, String string2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            infrasSourceType = configLocalState.sourceType;
        }
        if ((n8 &= 2) != 0) {
            string2 = configLocalState.curVersion;
        }
        return configLocalState.copy(infrasSourceType, string2);
    }

    public final InfrasSourceType component1() {
        return this.sourceType;
    }

    public final String component2() {
        return this.curVersion;
    }

    public final ConfigLocalState copy(InfrasSourceType infrasSourceType, String string2) {
        Intrinsics.h((Object)infrasSourceType, "sourceType");
        ConfigLocalState configLocalState = new ConfigLocalState(infrasSourceType, string2);
        return configLocalState;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ConfigLocalState;
        if (!bl2) {
            return false;
        }
        object = (ConfigLocalState)object;
        Object object2 = this.sourceType;
        InfrasSourceType infrasSourceType = ((ConfigLocalState)object).sourceType;
        if (object2 != infrasSourceType) {
            return false;
        }
        object2 = this.curVersion;
        object = ((ConfigLocalState)object).curVersion;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getCurVersion() {
        return this.curVersion;
    }

    public final InfrasSourceType getSourceType() {
        return this.sourceType;
    }

    public int hashCode() {
        int n8;
        InfrasSourceType infrasSourceType = this.sourceType;
        int n9 = ((Object)((Object)infrasSourceType)).hashCode() * 31;
        String string2 = this.curVersion;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        return n9 + n8;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ConfigLocalState(sourceType=");
        Object object = this.sourceType;
        stringBuilder.append(object);
        stringBuilder.append(", curVersion=");
        object = this.curVersion;
        stringBuilder.append((String)object);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }
}

