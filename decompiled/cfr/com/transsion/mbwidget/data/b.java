/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.data;

import com.transsion.moviedetailapi.bean.Subject;
import kotlin.jvm.internal.Intrinsics;

public final class b {
    private final int a;
    private final Subject b;

    public b(int n8, Subject subject) {
        Intrinsics.h(subject, "subject");
        this.a = n8;
        this.b = subject;
    }

    public final int a() {
        return this.a;
    }

    public final Subject b() {
        return this.b;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof b;
        if (n8 == 0) {
            return false;
        }
        object = (b)object;
        n8 = this.a;
        int n9 = ((b)object).a;
        if (n8 != n9) {
            return false;
        }
        Subject subject = this.b;
        object = ((b)object).b;
        boolean bl2 = Intrinsics.c(subject, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        int n8 = this.a * 31;
        int n9 = this.b.hashCode();
        return n8 + n9;
    }

    public String toString() {
        int n8 = this.a;
        Subject subject = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ShowItem(position=");
        stringBuilder.append(n8);
        stringBuilder.append(", subject=");
        stringBuilder.append(subject);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

