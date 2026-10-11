/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.analytics;

public class a {
    public String a;
    public long b;
    public boolean c;
    public boolean d;
    public long e;
    public String f;
    public String g;
    public String h;
    public String i;
    public int j;
    public int k;

    public a() {
        String string2;
        long l8;
        this.b = l8 = System.currentTimeMillis();
        this.a = string2 = String.valueOf(System.currentTimeMillis());
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RequestAnalyticsData{requestId='");
        String string2 = this.a;
        stringBuilder.append(string2);
        int n8 = 39;
        stringBuilder.append((char)n8);
        stringBuilder.append(", requestSubId='");
        stringBuilder.append((String)null);
        stringBuilder.append((char)n8);
        stringBuilder.append(", requestStartTime=");
        long l8 = this.b;
        stringBuilder.append(l8);
        stringBuilder.append(", subRequestStartTime=");
        l8 = 0L;
        stringBuilder.append(l8);
        stringBuilder.append(", isIpConnect=");
        boolean bl = this.c;
        stringBuilder.append(bl);
        stringBuilder.append(", isGateway=");
        bl = this.d;
        stringBuilder.append(bl);
        stringBuilder.append(", requestSize=");
        long l9 = this.e;
        stringBuilder.append(l9);
        stringBuilder.append(", responseSize=");
        stringBuilder.append(l8);
        stringBuilder.append(", ip='");
        stringBuilder.append((String)null);
        stringBuilder.append((char)n8);
        stringBuilder.append(", host='");
        String string3 = this.f;
        stringBuilder.append(string3);
        stringBuilder.append((char)n8);
        stringBuilder.append(", netQuality=");
        stringBuilder.append(0);
        stringBuilder.append(", path='");
        string3 = this.g;
        stringBuilder.append(string3);
        stringBuilder.append((char)n8);
        stringBuilder.append(", originUrl='");
        string3 = this.h;
        stringBuilder.append(string3);
        stringBuilder.append((char)n8);
        stringBuilder.append(", originHost='");
        string3 = this.i;
        stringBuilder.append(string3);
        stringBuilder.append((char)n8);
        stringBuilder.append(", domain='");
        stringBuilder.append((String)null);
        stringBuilder.append((char)n8);
        stringBuilder.append(", result='");
        stringBuilder.append((String)null);
        stringBuilder.append((char)n8);
        stringBuilder.append(", retryTime=");
        n8 = this.j;
        stringBuilder.append(n8);
        stringBuilder.append(", responseCode=");
        n8 = this.k;
        stringBuilder.append(n8);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

