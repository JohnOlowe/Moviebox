/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.base.infras_config.model;

import com.transsion.base.infras_config.model.ConfigInitRspCode;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ConfigInitData {
    private final ConfigInitRspCode code;
    private final List items;
    private final String version;

    public ConfigInitData() {
        this(null, null, null, 7, null);
    }

    public ConfigInitData(String string2, List list2, ConfigInitRspCode configInitRspCode) {
        this.version = string2;
        this.items = list2;
        this.code = configInitRspCode;
    }

    public /* synthetic */ ConfigInitData(String string2, List list2, ConfigInitRspCode configInitRspCode, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n9 = n8 & 2) != 0) {
            list2 = null;
        }
        if ((n8 &= 4) != 0) {
            configInitRspCode = null;
        }
        this(string2, list2, configInitRspCode);
    }

    public static /* synthetic */ ConfigInitData copy$default(ConfigInitData configInitData, String string2, List list2, ConfigInitRspCode configInitRspCode, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = configInitData.version;
        }
        if ((n9 = n8 & 2) != 0) {
            list2 = configInitData.items;
        }
        if ((n8 &= 4) != 0) {
            configInitRspCode = configInitData.code;
        }
        return configInitData.copy(string2, list2, configInitRspCode);
    }

    public final String component1() {
        return this.version;
    }

    public final List component2() {
        return this.items;
    }

    public final ConfigInitRspCode component3() {
        return this.code;
    }

    public final ConfigInitData copy(String string2, List list2, ConfigInitRspCode configInitRspCode) {
        ConfigInitData configInitData = new ConfigInitData(string2, list2, configInitRspCode);
        return configInitData;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ConfigInitData;
        if (!bl2) {
            return false;
        }
        object = (ConfigInitData)object;
        Object object2 = this.version;
        Object object3 = ((ConfigInitData)object).version;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.items;
        object3 = ((ConfigInitData)object).items;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.code;
        object = ((ConfigInitData)object).code;
        if (object2 != object) {
            return false;
        }
        return bl;
    }

    public final ConfigInitRspCode getCode() {
        return this.code;
    }

    public final List getItems() {
        return this.items;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.version;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.items;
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
        stringBuilder.append("ConfigInitData(version=");
        Object object = this.version;
        stringBuilder.append((String)object);
        stringBuilder.append(", items=");
        object = this.items;
        stringBuilder.append(object);
        stringBuilder.append(", code=");
        object = this.code;
        stringBuilder.append(object);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }
}

