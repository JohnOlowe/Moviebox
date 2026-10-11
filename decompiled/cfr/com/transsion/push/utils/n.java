/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import com.transsion.core.utils.d;

public final class n {
    public static String a() {
        String string2;
        int n8;
        int n9 = d.c();
        if (n9 != (n8 = -101)) {
            n8 = -1;
            string2 = "";
            if (n9 != n8 && n9 != 0) {
                n8 = 1;
                if (n9 != n8) {
                    n8 = 2;
                    if (n9 != n8) {
                        n8 = 3;
                        if (n9 == n8) {
                            string2 = "4G";
                        }
                    } else {
                        string2 = "3G";
                    }
                } else {
                    string2 = "2G";
                }
            }
        } else {
            string2 = "wifi";
        }
        return string2;
    }

    public static String b() {
        String string2 = "wifi";
        String string3 = n.a();
        boolean bl = string2.equals(string3);
        if (bl) {
            return string2;
        }
        string2 = "";
        boolean bl2 = string2.equals(string3);
        if (bl2) {
            return "no_network";
        }
        return "mobile";
    }

    public static boolean c() {
        String string2 = n.a();
        return "wifi".equals(string2);
    }
}

