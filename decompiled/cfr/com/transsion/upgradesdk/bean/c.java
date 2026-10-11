/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upgradesdk.bean;

import kotlin.enums.EnumEntriesKt;

public final class c
extends Enum {
    public static final /* enum */ c b;
    public static final /* enum */ c c;
    public static final /* enum */ c d;
    public static final /* synthetic */ c[] e;
    public final int a;

    static {
        c c9;
        c c10;
        c c11;
        b = c11 = new c("STATUS_DEFAULT", 0, 0);
        int n8 = 1;
        c = c10 = new c("DEFAULT", n8, n8);
        int n9 = 2;
        d = c9 = new c("CUSTOM", n9, n9);
        Enum[] enumArray = new c[3];
        enumArray[0] = c11;
        enumArray[n8] = c10;
        enumArray[n9] = c9;
        e = enumArray;
        EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    public c() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.a = var3_2;
    }

    public static c valueOf(String string2) {
        return Enum.valueOf(c.class, string2);
    }

    public static c[] values() {
        return (c[])e.clone();
    }
}

