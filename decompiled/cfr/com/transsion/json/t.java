/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.json;

public final class t
extends Enum {
    public static final /* enum */ t a;
    public static final /* enum */ t b;
    private static final /* synthetic */ t[] c;

    static {
        t t8;
        t t9;
        a = t9 = new t("DEEP", 0);
        int n8 = 1;
        b = t8 = new t("SHALLOW", n8);
        t[] tArray = new t[2];
        tArray[0] = t9;
        tArray[n8] = t8;
        c = tArray;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private t() {
        void var2_-1;
        void var1_-1;
    }

    public static t valueOf(String string2) {
        return Enum.valueOf(t.class, string2);
    }

    public static t[] values() {
        return (t[])c.clone();
    }
}

