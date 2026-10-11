/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.util;

import java.io.Serializable;
import java.text.DecimalFormat;
import java.text.Format;

public abstract class n {
    public static final String a(int n8) {
        Serializable serializable = new DecimalFormat("00");
        Object object = n8;
        object = ((Format)serializable).format(object);
        serializable = new StringBuilder();
        ((StringBuilder)serializable).append("S");
        ((StringBuilder)serializable).append((String)object);
        return ((StringBuilder)serializable).toString();
    }

    public static final String b(int n8, int n9, boolean bl) {
        String string2 = "00";
        Serializable serializable = new DecimalFormat(string2);
        if (n9 <= 0) {
            String string3 = bl ? "EP" : "Ch";
            Object object = n8;
            object = ((Format)serializable).format(object);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string3);
            stringBuilder.append((String)object);
            return stringBuilder.toString();
        }
        Object object = n9;
        object = ((Format)serializable).format(object);
        String string4 = bl ? " EP" : " Ch";
        Object object2 = n8;
        object2 = ((Format)serializable).format(object2);
        serializable = new StringBuilder();
        ((StringBuilder)serializable).append("S");
        ((StringBuilder)serializable).append((String)object);
        ((StringBuilder)serializable).append(string4);
        ((StringBuilder)serializable).append((String)object2);
        return ((StringBuilder)serializable).toString();
    }

    public static final String c(int n8, boolean bl) {
        Object object = "00";
        Serializable serializable = new DecimalFormat((String)object);
        int n9 = 100;
        if (n8 < n9) {
            String string2 = bl ? "EP" : "Ch";
            Object object2 = n8;
            object2 = ((Format)serializable).format(object2);
            serializable = new StringBuilder();
            ((StringBuilder)serializable).append(string2);
            ((StringBuilder)serializable).append((String)object2);
            return ((StringBuilder)serializable).toString();
        }
        int n10 = n8 / 100;
        object = n10;
        object = ((Format)serializable).format(object);
        String string3 = bl ? " EP" : " Ch";
        Object object3 = n8 %= n9;
        object3 = ((Format)serializable).format(object3);
        serializable = new StringBuilder();
        ((StringBuilder)serializable).append("S");
        ((StringBuilder)serializable).append((String)object);
        ((StringBuilder)serializable).append(string3);
        ((StringBuilder)serializable).append((String)object3);
        return ((StringBuilder)serializable).toString();
    }
}

