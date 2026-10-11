/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class EntitlementsBean
implements Serializable {
    private String entitlementKey;
    private List properties;

    public EntitlementsBean(String string2, List list2) {
        this.entitlementKey = string2;
        this.properties = list2;
    }

    public static /* synthetic */ EntitlementsBean copy$default(EntitlementsBean entitlementsBean, String string2, List list2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = entitlementsBean.entitlementKey;
        }
        if ((n8 &= 2) != 0) {
            list2 = entitlementsBean.properties;
        }
        return entitlementsBean.copy(string2, list2);
    }

    public final String component1() {
        return this.entitlementKey;
    }

    public final List component2() {
        return this.properties;
    }

    public final EntitlementsBean copy(String string2, List list2) {
        EntitlementsBean entitlementsBean = new EntitlementsBean(string2, list2);
        return entitlementsBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof EntitlementsBean;
        if (!bl2) {
            return false;
        }
        object = (EntitlementsBean)object;
        Object object2 = this.entitlementKey;
        String string2 = ((EntitlementsBean)object).entitlementKey;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.properties;
        object = ((EntitlementsBean)object).properties;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getEntitlementKey() {
        return this.entitlementKey;
    }

    public final List getProperties() {
        return this.properties;
    }

    public int hashCode() {
        int n8;
        String string2 = this.entitlementKey;
        int n9 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n8 *= 31;
        List list2 = this.properties;
        if (list2 != null) {
            n9 = ((Object)list2).hashCode();
        }
        return n8 + n9;
    }

    public final void setEntitlementKey(String string2) {
        this.entitlementKey = string2;
    }

    public final void setProperties(List list2) {
        this.properties = list2;
    }

    public String toString() {
        String string2 = this.entitlementKey;
        List list2 = this.properties;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("EntitlementsBean(entitlementKey=");
        stringBuilder.append(string2);
        stringBuilder.append(", properties=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

