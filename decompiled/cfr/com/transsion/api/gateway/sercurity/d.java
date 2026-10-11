/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.sercurity;

public final class d
extends Enum {
    public static final /* enum */ d a;
    public static final /* enum */ d b;
    public static final /* enum */ d c;
    public static final /* synthetic */ d[] d;

    static {
        d d9;
        d d10;
        d d11;
        a = d11 = new d("HmacSHA1", 0);
        int n8 = 1;
        b = d10 = new d("HmacSHA256", n8);
        int n9 = 2;
        c = d9 = new d("HmacMD5", n9);
        d[] dArray = new d[3];
        dArray[0] = d11;
        dArray[n8] = d10;
        dArray[n9] = d9;
        d = dArray;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    public d() {
        void var2_-1;
        void var1_-1;
    }

    public static d valueOf(String string2) {
        return Enum.valueOf(d.class, string2);
    }

    public static d[] values() {
        return (d[])d.clone();
    }
}

