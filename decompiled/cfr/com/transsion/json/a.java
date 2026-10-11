/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.json;

public final class a
extends Enum {
    public static final /* enum */ a a;
    public static final /* enum */ a b;
    private static final /* synthetic */ a[] c;

    static {
        a a9;
        a a10;
        a = a10 = new a("OBJECT", 0);
        int n8 = 1;
        b = a9 = new a("ARRAY", n8);
        a[] aArray = new a[2];
        aArray[0] = a10;
        aArray[n8] = a9;
        c = aArray;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private a() {
        void var2_-1;
        void var1_-1;
    }

    public static a valueOf(String string2) {
        return Enum.valueOf(a.class, string2);
    }

    public static a[] values() {
        return (a[])c.clone();
    }
}

