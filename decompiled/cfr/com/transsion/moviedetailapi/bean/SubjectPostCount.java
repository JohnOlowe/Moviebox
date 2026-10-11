/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class SubjectPostCount
implements Serializable {
    private String count;

    public SubjectPostCount(String string2) {
        this.count = string2;
    }

    public static /* synthetic */ SubjectPostCount copy$default(SubjectPostCount subjectPostCount, String string2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            string2 = subjectPostCount.count;
        }
        return subjectPostCount.copy(string2);
    }

    public final String component1() {
        return this.count;
    }

    public final SubjectPostCount copy(String string2) {
        SubjectPostCount subjectPostCount = new SubjectPostCount(string2);
        return subjectPostCount;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SubjectPostCount;
        if (!bl2) {
            return false;
        }
        object = (SubjectPostCount)object;
        String string2 = this.count;
        object = ((SubjectPostCount)object).count;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getCount() {
        return this.count;
    }

    public int hashCode() {
        int n8;
        String string2 = this.count;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        return n8;
    }

    public final void setCount(String string2) {
        this.count = string2;
    }

    public String toString() {
        String string2 = this.count;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SubjectPostCount(count=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

