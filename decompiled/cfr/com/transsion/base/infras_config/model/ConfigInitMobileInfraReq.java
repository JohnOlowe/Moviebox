/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.base.infras_config.model;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ConfigInitMobileInfraReq {
    private final List sourceVersions;
    private final String version;

    public ConfigInitMobileInfraReq() {
        this(null, null, 3, null);
    }

    public ConfigInitMobileInfraReq(List list2, String string2) {
        this.sourceVersions = list2;
        this.version = string2;
    }

    public /* synthetic */ ConfigInitMobileInfraReq(List list2, String string2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = null;
        }
        if ((n8 &= 2) != 0) {
            string2 = null;
        }
        this(list2, string2);
    }

    public static /* synthetic */ ConfigInitMobileInfraReq copy$default(ConfigInitMobileInfraReq configInitMobileInfraReq, List list2, String string2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = configInitMobileInfraReq.sourceVersions;
        }
        if ((n8 &= 2) != 0) {
            string2 = configInitMobileInfraReq.version;
        }
        return configInitMobileInfraReq.copy(list2, string2);
    }

    public final List component1() {
        return this.sourceVersions;
    }

    public final String component2() {
        return this.version;
    }

    public final ConfigInitMobileInfraReq copy(List list2, String string2) {
        ConfigInitMobileInfraReq configInitMobileInfraReq = new ConfigInitMobileInfraReq(list2, string2);
        return configInitMobileInfraReq;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ConfigInitMobileInfraReq;
        if (!bl2) {
            return false;
        }
        object = (ConfigInitMobileInfraReq)object;
        Object object2 = this.sourceVersions;
        List list2 = ((ConfigInitMobileInfraReq)object).sourceVersions;
        bl2 = Intrinsics.c(object2, list2);
        if (!bl2) {
            return false;
        }
        object2 = this.version;
        object = ((ConfigInitMobileInfraReq)object).version;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getSourceVersions() {
        return this.sourceVersions;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int n8;
        List list2 = this.sourceVersions;
        int n9 = 0;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        n8 *= 31;
        String string2 = this.version;
        if (string2 != null) {
            n9 = string2.hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ConfigInitMobileInfraReq(sourceVersions=");
        Object object = this.sourceVersions;
        stringBuilder.append(object);
        stringBuilder.append(", version=");
        object = this.version;
        stringBuilder.append((String)object);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }
}

