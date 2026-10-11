/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.bean;

import com.transsion.search.bean.SearchSubject;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class AccurateSubject
implements Serializable {
    private final List seasons;
    private final SearchSubject subject;

    public AccurateSubject(SearchSubject searchSubject, List list2) {
        this.subject = searchSubject;
        this.seasons = list2;
    }

    public static /* synthetic */ AccurateSubject copy$default(AccurateSubject accurateSubject, SearchSubject searchSubject, List list2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            searchSubject = accurateSubject.subject;
        }
        if ((n8 &= 2) != 0) {
            list2 = accurateSubject.seasons;
        }
        return accurateSubject.copy(searchSubject, list2);
    }

    public final SearchSubject component1() {
        return this.subject;
    }

    public final List component2() {
        return this.seasons;
    }

    public final AccurateSubject copy(SearchSubject searchSubject, List list2) {
        AccurateSubject accurateSubject = new AccurateSubject(searchSubject, list2);
        return accurateSubject;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof AccurateSubject;
        if (!bl2) {
            return false;
        }
        object = (AccurateSubject)object;
        Object object2 = this.subject;
        SearchSubject searchSubject = ((AccurateSubject)object).subject;
        bl2 = Intrinsics.c(object2, searchSubject);
        if (!bl2) {
            return false;
        }
        object2 = this.seasons;
        object = ((AccurateSubject)object).seasons;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getSeasons() {
        return this.seasons;
    }

    public final SearchSubject getSubject() {
        return this.subject;
    }

    public int hashCode() {
        int n8;
        SearchSubject searchSubject = this.subject;
        int n9 = 0;
        if (searchSubject == null) {
            n8 = 0;
            searchSubject = null;
        } else {
            n8 = searchSubject.hashCode();
        }
        n8 *= 31;
        List list2 = this.seasons;
        if (list2 != null) {
            n9 = ((Object)list2).hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        SearchSubject searchSubject = this.subject;
        List list2 = this.seasons;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AccurateSubject(subject=");
        stringBuilder.append(searchSubject);
        stringBuilder.append(", seasons=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

