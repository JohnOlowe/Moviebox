/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.http.d;

public final class h
extends Enum {
    public static final /* enum */ h a;
    public static final /* enum */ h b;
    public static final /* enum */ h c;
    public static final /* enum */ h d;
    public static final /* enum */ h e;
    public static final /* enum */ h f;
    public static final /* enum */ h g;
    public static final /* enum */ h h;
    public static final /* enum */ h i;
    public static final /* enum */ h j;
    public static final /* enum */ h k;
    private final String l;

    static {
        h h9;
        String string2 = "GET";
        a = h9 = new h(string2, 0, string2);
        string2 = "POST";
        b = h9 = new h(string2, 1, string2);
        string2 = "PUT";
        c = h9 = new h(string2, 2, string2);
        string2 = "PATCH";
        d = h9 = new h(string2, 3, string2);
        string2 = "HEAD";
        e = h9 = new h(string2, 4, string2);
        string2 = "MOVE";
        f = h9 = new h(string2, 5, string2);
        string2 = "COPY";
        g = h9 = new h(string2, 6, string2);
        string2 = "DELETE";
        h = h9 = new h(string2, 7, string2);
        string2 = "OPTIONS";
        i = h9 = new h(string2, 8, string2);
        string2 = "TRACE";
        j = h9 = new h(string2, 9, string2);
        string2 = "CONNECT";
        k = h9 = new h(string2, 10, string2);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private h() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.l = var3_2;
    }

    public String toString() {
        return this.l;
    }
}

