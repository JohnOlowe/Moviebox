/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation.bean;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class EducationInterestResp
implements Serializable {
    private final List options;

    public EducationInterestResp(List list2) {
        Intrinsics.h(list2, "options");
        this.options = list2;
    }

    public static /* synthetic */ EducationInterestResp copy$default(EducationInterestResp educationInterestResp, List list2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            list2 = educationInterestResp.options;
        }
        return educationInterestResp.copy(list2);
    }

    public final List component1() {
        return this.options;
    }

    public final EducationInterestResp copy(List list2) {
        Intrinsics.h(list2, "options");
        EducationInterestResp educationInterestResp = new EducationInterestResp(list2);
        return educationInterestResp;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof EducationInterestResp;
        if (!bl2) {
            return false;
        }
        object = (EducationInterestResp)object;
        List list2 = this.options;
        object = ((EducationInterestResp)object).options;
        boolean bl3 = Intrinsics.c(list2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getOptions() {
        return this.options;
    }

    public int hashCode() {
        return ((Object)this.options).hashCode();
    }

    public String toString() {
        List list2 = this.options;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("EducationInterestResp(options=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

