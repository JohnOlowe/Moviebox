/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class MySubject
implements Serializable {
    private int haveSeenCount;
    private List wantSubjects;
    private int wantToSeeCount;

    public MySubject(int n8, int n9, List list2) {
        this.wantToSeeCount = n8;
        this.haveSeenCount = n9;
        this.wantSubjects = list2;
    }

    public static /* synthetic */ MySubject copy$default(MySubject mySubject, int n8, int n9, List list2, int n10, Object object) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            n8 = mySubject.wantToSeeCount;
        }
        if ((n11 = n10 & 2) != 0) {
            n9 = mySubject.haveSeenCount;
        }
        if ((n10 &= 4) != 0) {
            list2 = mySubject.wantSubjects;
        }
        return mySubject.copy(n8, n9, list2);
    }

    public final int component1() {
        return this.wantToSeeCount;
    }

    public final int component2() {
        return this.haveSeenCount;
    }

    public final List component3() {
        return this.wantSubjects;
    }

    public final MySubject copy(int n8, int n9, List list2) {
        MySubject mySubject = new MySubject(n8, n9, list2);
        return mySubject;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof MySubject;
        if (n8 == 0) {
            return false;
        }
        object = (MySubject)object;
        n8 = this.wantToSeeCount;
        int n9 = ((MySubject)object).wantToSeeCount;
        if (n8 != n9) {
            return false;
        }
        n8 = this.haveSeenCount;
        n9 = ((MySubject)object).haveSeenCount;
        if (n8 != n9) {
            return false;
        }
        List list2 = this.wantSubjects;
        object = ((MySubject)object).wantSubjects;
        boolean bl2 = Intrinsics.c(list2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final int getHaveSeenCount() {
        return this.haveSeenCount;
    }

    public final List getWantSubjects() {
        return this.wantSubjects;
    }

    public final int getWantToSeeCount() {
        return this.wantToSeeCount;
    }

    public int hashCode() {
        int n8 = this.wantToSeeCount * 31;
        int n9 = this.haveSeenCount;
        n8 = (n8 + n9) * 31;
        List list2 = this.wantSubjects;
        if (list2 == null) {
            n9 = 0;
            list2 = null;
        } else {
            n9 = ((Object)list2).hashCode();
        }
        return n8 + n9;
    }

    public final void setHaveSeenCount(int n8) {
        this.haveSeenCount = n8;
    }

    public final void setWantSubjects(List list2) {
        this.wantSubjects = list2;
    }

    public final void setWantToSeeCount(int n8) {
        this.wantToSeeCount = n8;
    }

    public String toString() {
        int n8 = this.wantToSeeCount;
        int n9 = this.haveSeenCount;
        List list2 = this.wantSubjects;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MySubject(wantToSeeCount=");
        stringBuilder.append(n8);
        stringBuilder.append(", haveSeenCount=");
        stringBuilder.append(n9);
        stringBuilder.append(", wantSubjects=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

