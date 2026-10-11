/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class BffMySubject {
    private final Integer haveSeenCount;
    private final List wantSubjects;
    private final Integer wantToSeeCount;

    public BffMySubject(Integer n8, Integer n9, List list2) {
        this.wantToSeeCount = n8;
        this.haveSeenCount = n9;
        this.wantSubjects = list2;
    }

    public static /* synthetic */ BffMySubject copy$default(BffMySubject bffMySubject, Integer n8, Integer n9, List list2, int n10, Object object) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            n8 = bffMySubject.wantToSeeCount;
        }
        if ((n11 = n10 & 2) != 0) {
            n9 = bffMySubject.haveSeenCount;
        }
        if ((n10 &= 4) != 0) {
            list2 = bffMySubject.wantSubjects;
        }
        return bffMySubject.copy(n8, n9, list2);
    }

    public final Integer component1() {
        return this.wantToSeeCount;
    }

    public final Integer component2() {
        return this.haveSeenCount;
    }

    public final List component3() {
        return this.wantSubjects;
    }

    public final BffMySubject copy(Integer n8, Integer n9, List list2) {
        BffMySubject bffMySubject = new BffMySubject(n8, n9, list2);
        return bffMySubject;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof BffMySubject;
        if (!bl2) {
            return false;
        }
        object = (BffMySubject)object;
        Object object2 = this.wantToSeeCount;
        Integer n8 = ((BffMySubject)object).wantToSeeCount;
        bl2 = Intrinsics.c(object2, n8);
        if (!bl2) {
            return false;
        }
        object2 = this.haveSeenCount;
        n8 = ((BffMySubject)object).haveSeenCount;
        bl2 = Intrinsics.c(object2, n8);
        if (!bl2) {
            return false;
        }
        object2 = this.wantSubjects;
        object = ((BffMySubject)object).wantSubjects;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Integer getHaveSeenCount() {
        return this.haveSeenCount;
    }

    public final List getWantSubjects() {
        return this.wantSubjects;
    }

    public final Integer getWantToSeeCount() {
        return this.wantToSeeCount;
    }

    public int hashCode() {
        int n8;
        int n9;
        Integer n10 = this.wantToSeeCount;
        int n11 = 0;
        if (n10 == null) {
            n9 = 0;
            n10 = null;
        } else {
            n9 = ((Object)n10).hashCode();
        }
        n9 *= 31;
        Object object = this.haveSeenCount;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.wantSubjects;
        if (object != null) {
            n11 = object.hashCode();
        }
        return n9 + n11;
    }

    public String toString() {
        Integer n8 = this.wantToSeeCount;
        Integer n9 = this.haveSeenCount;
        List list2 = this.wantSubjects;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BffMySubject(wantToSeeCount=");
        stringBuilder.append(n8);
        stringBuilder.append(", haveSeenCount=");
        stringBuilder.append(n9);
        stringBuilder.append(", wantSubjects=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

