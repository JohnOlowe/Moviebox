/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.data;

import com.transsion.athena.taaneh.aethna;
import com.transsion.athena.taaneh.anehat;
import java.util.concurrent.CopyOnWriteArrayList;

public class athena {
    private static int a;
    private static CopyOnWriteArrayList b;

    static {
        CopyOnWriteArrayList copyOnWriteArrayList;
        b = copyOnWriteArrayList = new CopyOnWriteArrayList();
    }

    public static CopyOnWriteArrayList a() {
        return b;
    }

    public static boolean a(int n8) {
        CopyOnWriteArrayList copyOnWriteArrayList = b;
        Integer n9 = n8;
        boolean bl = copyOnWriteArrayList.contains(n9);
        if (!bl) {
            copyOnWriteArrayList = b;
            Integer n10 = n8;
            return copyOnWriteArrayList.add(n10);
        }
        return false;
    }

    public static boolean a(long l8) {
        CopyOnWriteArrayList copyOnWriteArrayList = b;
        Integer n8 = anehat.a(l8);
        return copyOnWriteArrayList.contains(n8);
    }

    public static int b() {
        return a;
    }

    public static void b(int n8) {
        int n9 = a;
        if (n9 != 0) {
            String string2 = "The host appId has been set 2 times";
            aethna.a(string2);
        }
        a = n8;
    }
}

