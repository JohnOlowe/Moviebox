/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.aatnhe;

import android.text.TextUtils;
import java.util.Objects;

public class athena {
    public String a;
    public String b;
    public int c;
    public int d;
    public int e;
    public boolean f;

    public athena() {
    }

    public athena(String string2, String string3, int n8, int n9, int n10, boolean bl) {
        this.a = string2;
        this.b = string3;
        this.c = n8;
        this.d = n9;
        this.e = n10;
        this.f = bl;
    }

    public String a() {
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = this.a;
        stringBuilder.append(string2);
        string2 = "-";
        stringBuilder.append(string2);
        String string3 = this.b;
        stringBuilder.append(string3);
        stringBuilder.append(string2);
        int n8 = this.d;
        stringBuilder.append(n8);
        stringBuilder.append(string2);
        int n9 = this.c;
        stringBuilder.append(n9);
        return stringBuilder.toString();
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        boolean bl = object instanceof athena;
        if (bl) {
            object = (athena)object;
            String string2 = this.a();
            object = ((athena)object).a();
            return TextUtils.equals(string2, (CharSequence)object);
        }
        return false;
    }

    public int hashCode() {
        String string2 = this.a;
        String string3 = this.b;
        Integer n8 = this.c;
        Integer n9 = this.d;
        Integer n10 = this.e;
        Boolean bl = this.f;
        Object[] objectArray = new Object[]{string2, string3, n8, n9, n10, bl};
        return Objects.hash(objectArray);
    }
}

