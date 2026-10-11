/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget;

import kotlin.jvm.internal.Intrinsics;

final class SportSchedulePreviewWidgetProvider$Companion$a {
    private final String a;
    private final int b;
    private final int c;

    public SportSchedulePreviewWidgetProvider$Companion$a(String string2, int n8, int n9) {
        Intrinsics.h(string2, "name");
        this.a = string2;
        this.b = n8;
        this.c = n9;
    }

    public final int a() {
        return this.c;
    }

    public final String b() {
        return this.a;
    }

    public final int c() {
        return this.b;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof SportSchedulePreviewWidgetProvider$Companion$a;
        if (n8 == 0) {
            return false;
        }
        object = (SportSchedulePreviewWidgetProvider$Companion$a)object;
        String string2 = this.a;
        String string3 = ((SportSchedulePreviewWidgetProvider$Companion$a)object).a;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.b;
        int n9 = ((SportSchedulePreviewWidgetProvider$Companion$a)object).b;
        if (n8 != n9) {
            return false;
        }
        n8 = this.c;
        int n10 = ((SportSchedulePreviewWidgetProvider$Companion$a)object).c;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        int n8 = this.a.hashCode() * 31;
        int n9 = this.b;
        n8 = (n8 + n9) * 31;
        n9 = this.c;
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.a;
        int n8 = this.b;
        int n9 = this.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ReferenceSize(name=");
        stringBuilder.append(string2);
        stringBuilder.append(", widthDp=");
        stringBuilder.append(n8);
        stringBuilder.append(", heightDp=");
        stringBuilder.append(n9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

