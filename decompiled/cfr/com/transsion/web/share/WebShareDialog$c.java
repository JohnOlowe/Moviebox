/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.share;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class WebShareDialog$c {
    private final int a;
    private final int b;
    private final String c;
    private final String d;
    private final String e;

    public WebShareDialog$c(int n8, int n9, String string2, String string3, String string4) {
        Intrinsics.h(string2, "txt");
        Intrinsics.h(string3, "packageName");
        this.a = n8;
        this.b = n9;
        this.c = string2;
        this.d = string3;
        this.e = string4;
    }

    public /* synthetic */ WebShareDialog$c(int n8, int n9, String string2, String string3, String string4, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n10 &= 0x10) != 0) {
            string4 = null;
        }
        this(n8, n9, string2, string3, string4);
    }

    public final int a() {
        return this.b;
    }

    public final String b() {
        return this.e;
    }

    public final int c() {
        return this.a;
    }

    public final String d() {
        return this.d;
    }

    public final String e() {
        return this.c;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof WebShareDialog$c;
        if (n8 == 0) {
            return false;
        }
        object = (WebShareDialog$c)object;
        n8 = this.a;
        int n9 = ((WebShareDialog$c)object).a;
        if (n8 != n9) {
            return false;
        }
        n8 = this.b;
        n9 = ((WebShareDialog$c)object).b;
        if (n8 != n9) {
            return false;
        }
        String string2 = this.c;
        String string3 = ((WebShareDialog$c)object).c;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.d;
        string3 = ((WebShareDialog$c)object).d;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.e;
        object = ((WebShareDialog$c)object).e;
        boolean bl2 = Intrinsics.c(string2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        int n8 = this.a * 31;
        int n9 = this.b;
        n8 = (n8 + n9) * 31;
        n9 = this.c.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.d.hashCode();
        n8 = (n8 + n9) * 31;
        String string2 = this.e;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        int n8 = this.a;
        int n9 = this.b;
        String string2 = this.c;
        String string3 = this.d;
        String string4 = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ShareItem(iconRes=");
        stringBuilder.append(n8);
        stringBuilder.append(", appNameRes=");
        stringBuilder.append(n9);
        stringBuilder.append(", txt=");
        stringBuilder.append(string2);
        stringBuilder.append(", packageName=");
        stringBuilder.append(string3);
        stringBuilder.append(", backPackageName=");
        stringBuilder.append(string4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

