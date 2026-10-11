/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class Count
implements Serializable {
    private String name;
    private Integer num;
    private Integer subjectType;

    public Count(Integer n8, String string2, Integer n9) {
        this.subjectType = n8;
        this.name = string2;
        this.num = n9;
    }

    public static /* synthetic */ Count copy$default(Count count, Integer n8, String string2, Integer n9, int n10, Object object) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            n8 = count.subjectType;
        }
        if ((n11 = n10 & 2) != 0) {
            string2 = count.name;
        }
        if ((n10 &= 4) != 0) {
            n9 = count.num;
        }
        return count.copy(n8, string2, n9);
    }

    public final Integer component1() {
        return this.subjectType;
    }

    public final String component2() {
        return this.name;
    }

    public final Integer component3() {
        return this.num;
    }

    public final Count copy(Integer n8, String string2, Integer n9) {
        Count count = new Count(n8, string2, n9);
        return count;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof Count;
        if (!bl2) {
            return false;
        }
        object = (Count)object;
        Object object2 = this.subjectType;
        Object object3 = ((Count)object).subjectType;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.name;
        object3 = ((Count)object).name;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.num;
        object = ((Count)object).num;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getNum() {
        return this.num;
    }

    public final Integer getSubjectType() {
        return this.subjectType;
    }

    public int hashCode() {
        int n8;
        int n9;
        Integer n10 = this.subjectType;
        int n11 = 0;
        if (n10 == null) {
            n9 = 0;
            n10 = null;
        } else {
            n9 = ((Object)n10).hashCode();
        }
        n9 *= 31;
        Object object = this.name;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.num;
        if (object != null) {
            n11 = object.hashCode();
        }
        return n9 + n11;
    }

    public final void setName(String string2) {
        this.name = string2;
    }

    public final void setNum(Integer n8) {
        this.num = n8;
    }

    public final void setSubjectType(Integer n8) {
        this.subjectType = n8;
    }

    public String toString() {
        Integer n8 = this.subjectType;
        String string2 = this.name;
        Integer n9 = this.num;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Count(subjectType=");
        stringBuilder.append(n8);
        stringBuilder.append(", name=");
        stringBuilder.append(string2);
        stringBuilder.append(", num=");
        stringBuilder.append(n9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

