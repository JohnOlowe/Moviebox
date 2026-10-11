/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import kotlin.jvm.internal.Intrinsics;

public final class j0 {
    private int a;
    private String b;
    private String c;
    private String d;
    private Long e;
    private Long f;
    private Long g;
    private int h;
    private int i;

    public j0(int n8, String string2, String string3, String string4, Long l8, Long l9, Long l10, int n9, int n10) {
        this.a = n8;
        this.b = string2;
        this.c = string3;
        this.d = string4;
        this.e = l8;
        this.f = l9;
        this.g = l10;
        this.h = n9;
        this.i = n10;
    }

    public final Long a() {
        return this.g;
    }

    public final int b() {
        return this.i;
    }

    public final int c() {
        return this.a;
    }

    public final String d() {
        return this.c;
    }

    public final String e() {
        return this.b;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof j0;
        if (n8 == 0) {
            return false;
        }
        object = (j0)object;
        n8 = this.a;
        int n9 = ((j0)object).a;
        if (n8 != n9) {
            return false;
        }
        Object object2 = this.b;
        Object object3 = ((j0)object).b;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.c;
        object3 = ((j0)object).c;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.d;
        object3 = ((j0)object).d;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.e;
        object3 = ((j0)object).e;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.f;
        object3 = ((j0)object).f;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.g;
        object3 = ((j0)object).g;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.h;
        n9 = ((j0)object).h;
        if (n8 != n9) {
            return false;
        }
        n8 = this.i;
        int n10 = ((j0)object).i;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public final int f() {
        return this.h;
    }

    public int hashCode() {
        int n8;
        int n9 = this.a * 31;
        Object object = this.b;
        int n10 = 0;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.c;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.d;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.e;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.f;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.g;
        if (object != null) {
            n10 = object.hashCode();
        }
        n9 = (n9 + n10) * 31;
        n8 = this.h;
        n9 = (n9 + n8) * 31;
        n8 = this.i;
        return n9 + n8;
    }

    public String toString() {
        int n8 = this.a;
        String string2 = this.b;
        String string3 = this.c;
        String string4 = this.d;
        Long l8 = this.e;
        Long l9 = this.f;
        Long l10 = this.g;
        int n9 = this.h;
        int n10 = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Video(id=");
        stringBuilder.append(n8);
        stringBuilder.append(", path=");
        stringBuilder.append(string2);
        stringBuilder.append(", name=");
        stringBuilder.append(string3);
        stringBuilder.append(", resolution=");
        stringBuilder.append(string4);
        stringBuilder.append(", size=");
        stringBuilder.append(l8);
        stringBuilder.append(", date=");
        stringBuilder.append(l9);
        stringBuilder.append(", duration=");
        stringBuilder.append(l10);
        stringBuilder.append(", width=");
        stringBuilder.append(n9);
        stringBuilder.append(", height=");
        stringBuilder.append(n10);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

