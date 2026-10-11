/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.gameres.aha;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class c {
    private String a;
    private String b;
    private Double c;
    private String d;
    private String e;
    private String f;

    public c() {
        this(null, null, null, null, null, null, 63, null);
    }

    public c(String string2, String string3, Double d9, String string4, String string5, String string6) {
        this.a = string2;
        this.b = string3;
        this.c = d9;
        this.d = string4;
        this.e = string5;
        this.f = string6;
    }

    public /* synthetic */ c(String object, String object2, Double object3, String object4, String string2, String string3, int n8, DefaultConstructorMarker object5) {
        String string4;
        int n9 = n8 & 1;
        if (n9 != 0) {
            n9 = 0;
            object5 = null;
        } else {
            object5 = object;
        }
        int n10 = n8 & 2;
        Object object6 = n10 != 0 ? null : object2;
        n10 = n8 & 4;
        Object object7 = n10 != 0 ? null : object3;
        n10 = n8 & 8;
        Object object8 = n10 != 0 ? null : object4;
        n10 = n8 & 0x10;
        String string5 = n10 != 0 ? null : string2;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            n8 = 0;
            string4 = null;
        } else {
            string4 = string3;
        }
        object = this;
        object2 = object5;
        object3 = object6;
        object4 = object7;
        string2 = object8;
        string3 = string5;
        this((String)object5, (String)object6, (Double)object7, (String)object8, string5, string4);
    }

    public final String a() {
        return this.f;
    }

    public final String b() {
        return this.e;
    }

    public final String c() {
        return this.b;
    }

    public final String d() {
        return this.d;
    }

    public final Double e() {
        return this.c;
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
        Object object2 = this.a;
        Object object3 = ((c)object).a;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.b;
        object3 = ((c)object).b;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.c;
        object3 = ((c)object).c;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.d;
        object3 = ((c)object).d;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.e;
        object3 = ((c)object).e;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.f;
        object = ((c)object).f;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String f() {
        return this.a;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.a;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.b;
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
            n8 = object.hashCode();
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
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.f;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.a;
        String string3 = this.b;
        Double d9 = this.c;
        String string4 = this.d;
        String string5 = this.e;
        String string6 = this.f;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AHAGameResInfo(title=");
        stringBuilder.append(string2);
        stringBuilder.append(", icon=");
        stringBuilder.append(string3);
        stringBuilder.append(", star=");
        stringBuilder.append(d9);
        stringBuilder.append(", size=");
        stringBuilder.append(string4);
        stringBuilder.append(", category=");
        stringBuilder.append(string5);
        stringBuilder.append(", appLink=");
        stringBuilder.append(string6);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

