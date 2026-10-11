/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.utils;

public abstract class j {
    public static final String a(int n8) {
        Object object;
        int n9 = (n8 /= 1000) % 60;
        int n10 = n8 / 60 % 60;
        int n11 = 10;
        String string2 = ":";
        String string3 = "0";
        if ((n8 /= 3600) > 0) {
            Object object2;
            StringBuilder stringBuilder;
            if (n9 < n11) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(string3);
                stringBuilder.append(n9);
                object2 = stringBuilder.toString();
            } else {
                object2 = n9;
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append(n8);
            stringBuilder.append(string2);
            stringBuilder.append(n10);
            stringBuilder.append(string2);
            stringBuilder.append(object2);
            object = stringBuilder.toString();
        } else {
            Object object3;
            StringBuilder stringBuilder;
            object = n10 > 0 ? Integer.valueOf(n10) : string3;
            if (n9 < n11) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(string3);
                stringBuilder.append(n9);
                object3 = stringBuilder.toString();
            } else {
                object3 = n9;
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append(object);
            stringBuilder.append(string2);
            stringBuilder.append(object3);
            object = stringBuilder.toString();
        }
        return object;
    }
}

