/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class InterestBean
implements Serializable {
    private final String id;
    private final String name;

    public InterestBean(String string2, String string3) {
        this.id = string2;
        this.name = string3;
    }

    public static /* synthetic */ InterestBean copy$default(InterestBean interestBean, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = interestBean.id;
        }
        if ((n8 &= 2) != 0) {
            string3 = interestBean.name;
        }
        return interestBean.copy(string2, string3);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final InterestBean copy(String string2, String string3) {
        InterestBean interestBean = new InterestBean(string2, string3);
        return interestBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof InterestBean;
        if (!bl2) {
            return false;
        }
        object = (InterestBean)object;
        String string2 = this.id;
        String string3 = ((InterestBean)object).id;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.name;
        object = ((InterestBean)object).name;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int n8;
        String string2 = this.id;
        int n9 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n8 *= 31;
        String string3 = this.name;
        if (string3 != null) {
            n9 = string3.hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.id;
        String string3 = this.name;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("InterestBean(id=");
        stringBuilder.append(string2);
        stringBuilder.append(", name=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

