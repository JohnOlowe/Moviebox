/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.data.anateh;

public final class anehat$athena
extends Enum {
    public static final /* enum */ anehat$athena a;
    public static final /* enum */ anehat$athena b;
    public static final /* enum */ anehat$athena c;
    public static final /* enum */ anehat$athena d;
    private final String e;

    static {
        anehat$athena anehat$athena;
        a = anehat$athena = new anehat$athena("EVENTS", 0, "events");
        b = anehat$athena = new anehat$athena("COUNTER", 1, "counter");
        c = anehat$athena = new anehat$athena("TID_CONFIG", 2, "tidconfig");
        d = anehat$athena = new anehat$athena("APPID_CONFIG", 3, "appidconfig");
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private anehat$athena() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.e = var3_2;
    }

    public String a() {
        return this.e;
    }
}

