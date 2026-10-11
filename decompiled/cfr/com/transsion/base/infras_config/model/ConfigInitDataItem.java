/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.base.infras_config.model;

import com.google.gson.JsonElement;
import com.transsion.base.infras_config.model.ConfigInitRspCode;
import com.transsion.base.infras_config.model.InfrasSourceType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ConfigInitDataItem {
    private final ConfigInitRspCode code;
    private final JsonElement configs;
    private final InfrasSourceType sourceType;
    private final String version;

    public ConfigInitDataItem() {
        this(null, null, null, null, 15, null);
    }

    public ConfigInitDataItem(InfrasSourceType infrasSourceType, String string2, JsonElement jsonElement, ConfigInitRspCode configInitRspCode) {
        this.sourceType = infrasSourceType;
        this.version = string2;
        this.configs = jsonElement;
        this.code = configInitRspCode;
    }

    public /* synthetic */ ConfigInitDataItem(InfrasSourceType infrasSourceType, String string2, JsonElement jsonElement, ConfigInitRspCode configInitRspCode, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            infrasSourceType = null;
        }
        if ((n9 = n8 & 2) != 0) {
            string2 = null;
        }
        if ((n9 = n8 & 4) != 0) {
            jsonElement = null;
        }
        if ((n8 &= 8) != 0) {
            configInitRspCode = null;
        }
        this(infrasSourceType, string2, jsonElement, configInitRspCode);
    }

    public static /* synthetic */ ConfigInitDataItem copy$default(ConfigInitDataItem configInitDataItem, InfrasSourceType infrasSourceType, String string2, JsonElement jsonElement, ConfigInitRspCode configInitRspCode, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            infrasSourceType = configInitDataItem.sourceType;
        }
        if ((n9 = n8 & 2) != 0) {
            string2 = configInitDataItem.version;
        }
        if ((n9 = n8 & 4) != 0) {
            jsonElement = configInitDataItem.configs;
        }
        if ((n8 &= 8) != 0) {
            configInitRspCode = configInitDataItem.code;
        }
        return configInitDataItem.copy(infrasSourceType, string2, jsonElement, configInitRspCode);
    }

    public final InfrasSourceType component1() {
        return this.sourceType;
    }

    public final String component2() {
        return this.version;
    }

    public final JsonElement component3() {
        return this.configs;
    }

    public final ConfigInitRspCode component4() {
        return this.code;
    }

    public final ConfigInitDataItem copy(InfrasSourceType infrasSourceType, String string2, JsonElement jsonElement, ConfigInitRspCode configInitRspCode) {
        ConfigInitDataItem configInitDataItem = new ConfigInitDataItem(infrasSourceType, string2, jsonElement, configInitRspCode);
        return configInitDataItem;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ConfigInitDataItem;
        if (!bl2) {
            return false;
        }
        object = (ConfigInitDataItem)object;
        Object object2 = this.sourceType;
        Object object3 = ((ConfigInitDataItem)object).sourceType;
        if (object2 != object3) {
            return false;
        }
        object2 = this.version;
        object3 = ((ConfigInitDataItem)object).version;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.configs;
        object3 = ((ConfigInitDataItem)object).configs;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.code;
        object = ((ConfigInitDataItem)object).code;
        if (object2 != object) {
            return false;
        }
        return bl;
    }

    public final ConfigInitRspCode getCode() {
        return this.code;
    }

    public final JsonElement getConfigs() {
        return this.configs;
    }

    public final InfrasSourceType getSourceType() {
        return this.sourceType;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int n8;
        int n9;
        InfrasSourceType infrasSourceType = this.sourceType;
        int n10 = 0;
        if (infrasSourceType == null) {
            n9 = 0;
            infrasSourceType = null;
        } else {
            n9 = ((Object)((Object)infrasSourceType)).hashCode();
        }
        n9 *= 31;
        Object object = this.version;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.configs;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.code;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ConfigInitDataItem(sourceType=");
        Object object = this.sourceType;
        stringBuilder.append(object);
        stringBuilder.append(", version=");
        object = this.version;
        stringBuilder.append((String)object);
        stringBuilder.append(", configs=");
        object = this.configs;
        stringBuilder.append(object);
        stringBuilder.append(", code=");
        object = this.code;
        stringBuilder.append(object);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }
}

