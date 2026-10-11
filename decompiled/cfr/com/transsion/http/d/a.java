/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.http.d;

import java.util.UUID;

public final class a
extends Enum {
    public static final /* enum */ a a;
    public static final /* enum */ a b;
    public static final /* enum */ a c;
    private final String d;

    static {
        a a9;
        a = a9 = new a("FORM", 0, "application/x-www-form-urlencoded");
        b = a9 = new a("JSON", 1, "application/json");
        CharSequence charSequence = new StringBuilder();
        charSequence.append("multipart/form-data;boundary=--");
        String string2 = UUID.randomUUID().toString();
        charSequence.append(string2);
        charSequence = charSequence.toString();
        c = a9 = new a("FILE", 2, (String)charSequence);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private a() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.d = var3_2;
    }

    public String toString() {
        return this.d;
    }
}

