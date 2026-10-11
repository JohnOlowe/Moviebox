/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.data;

public class anehat$athena {
    public String a;
    public long b;
    public String c;
    public int d;

    public anehat$athena(String string2, long l8, int n8, String string3) {
        this.a = string2;
        this.b = l8;
        this.d = n8;
        this.c = string3;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TidEvent{event='");
        String string2 = this.a;
        stringBuilder.append(string2);
        stringBuilder.append('\'');
        stringBuilder.append(", ts=");
        long l8 = this.b;
        stringBuilder.append(l8);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

