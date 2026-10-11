/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.report;

import androidx.compose.foundation.e;
import kotlin.jvm.internal.Intrinsics;

public final class c {
    private String a;
    private boolean b;

    public c(String string2, boolean bl) {
        Intrinsics.h(string2, "reportName");
        this.a = string2;
        this.b = bl;
    }

    public final String a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }

    public final void c(boolean bl) {
        this.b = bl;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof c;
        if (!bl2) {
            return false;
        }
        object = (c)object;
        String string2 = this.a;
        String string3 = ((c)object).a;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        bl2 = this.b;
        boolean bl3 = ((c)object).b;
        if (bl2 != bl3) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        int n8 = this.a.hashCode() * 31;
        int n9 = e.a(this.b);
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.a;
        boolean bl = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ReportBean(reportName=");
        stringBuilder.append(string2);
        stringBuilder.append(", isChecked=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

