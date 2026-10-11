/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.hatnea;

public class aatnhe$athena {
    public int a;
    public int b;
    public long c;

    aatnhe$athena(int n8, int n9, long l8) {
        this.a = n8;
        this.b = n9;
        this.c = l8;
    }

    public String a() {
        StringBuilder stringBuilder = new StringBuilder();
        int n8 = this.b;
        stringBuilder.append(n8);
        stringBuilder.append("-");
        long l8 = this.c;
        stringBuilder.append(l8);
        return stringBuilder.toString();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{appId=");
        int n8 = this.a;
        stringBuilder.append(n8);
        stringBuilder.append(", type=");
        n8 = this.b;
        stringBuilder.append(n8);
        stringBuilder.append(", version=");
        long l8 = this.c;
        stringBuilder.append(l8);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

