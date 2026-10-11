/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.staff.bean;

import com.transsion.moviedetailapi.bean.Subject;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n6.a;

public final class MovieStaffSubject
extends Subject
implements a,
Serializable {
    private final int itemType;

    public MovieStaffSubject() {
        this(0, 1, null);
    }

    public MovieStaffSubject(int n8) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, false, false, null, null, 0, false, false, 0L, null, null, 0L, null, 0, false, null, 0, null, null, null, null, null, 0, null, null, null, null, null, null, -1, -1 >>> 5, null);
        this.itemType = n8;
    }

    public /* synthetic */ MovieStaffSubject(int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = 1;
        if ((n9 &= n10) != 0) {
            n8 = n10;
        }
        this(n8);
    }

    public static /* synthetic */ MovieStaffSubject copy$default(MovieStaffSubject movieStaffSubject, int n8, int n9, Object object) {
        if ((n9 &= 1) != 0) {
            n8 = movieStaffSubject.itemType;
        }
        return movieStaffSubject.copy(n8);
    }

    public final int component1() {
        return this.itemType;
    }

    public final MovieStaffSubject copy(int n8) {
        MovieStaffSubject movieStaffSubject = new MovieStaffSubject(n8);
        return movieStaffSubject;
    }

    public boolean equals(Object object) {
        String string2;
        int n8;
        boolean bl = object instanceof MovieStaffSubject;
        if (bl && (n8 = Intrinsics.c(object = ((MovieStaffSubject)object).getSubjectId(), string2 = this.getSubjectId())) != 0 && (object = this.getSubjectId()) != null && (n8 = object.length()) != 0) {
            n8 = 1;
        } else {
            n8 = 0;
            object = null;
        }
        return n8 != 0;
    }

    public int getItemType() {
        return this.itemType;
    }

    public int hashCode() {
        String string2 = this.getSubjectId();
        int n8 = string2 != null ? string2.hashCode() : super.hashCode();
        return n8;
    }

    public String toString() {
        int n8 = this.itemType;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MovieStaffSubject(itemType=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

