/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.config;

import com.transsion.api.gateway.config.a$a;
import java.util.List;

public class a {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final long e;
    public final int f;
    public final long g;
    public final String h;
    public final List i;
    public final List j;
    public final List k;

    public a(a$a object) {
        long l8;
        int n8;
        this.a = n8 = ((a$a)object).a;
        this.b = n8 = ((a$a)object).b;
        this.c = n8 = ((a$a)object).c;
        this.d = n8 = ((a$a)object).d;
        this.e = l8 = ((a$a)object).e;
        this.f = n8 = ((a$a)object).i;
        this.g = l8 = ((a$a)object).f;
        Object object2 = ((a$a)object).g;
        this.h = object2;
        this.i = object2 = ((a$a)object).h;
        this.j = object2 = ((a$a)object).j;
        this.k = object = ((a$a)object).k;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("GatewayConfig{activateGatewayDns=");
        int n8 = this.a;
        stringBuilder.append(n8 != 0);
        stringBuilder.append(", useGateway=");
        n8 = this.b;
        stringBuilder.append(n8 != 0);
        stringBuilder.append(", activateTracking=");
        n8 = this.c;
        stringBuilder.append(n8 != 0);
        stringBuilder.append(", requestTimeout=");
        n8 = this.d;
        stringBuilder.append(n8);
        stringBuilder.append(", refreshInterval=");
        long l8 = this.e;
        stringBuilder.append(l8);
        stringBuilder.append(", configVersion=");
        n8 = this.f;
        stringBuilder.append(n8);
        stringBuilder.append(", metricsInterval=");
        l8 = this.g;
        stringBuilder.append(l8);
        stringBuilder.append(", gatewayHost='");
        Object object = this.h;
        stringBuilder.append((String)object);
        stringBuilder.append('\'');
        stringBuilder.append(", gatewayIp=");
        object = this.i;
        stringBuilder.append(object);
        stringBuilder.append(", useGatewayHostList=");
        object = this.j;
        stringBuilder.append(object);
        stringBuilder.append(", gatewayStrategy=");
        object = this.k;
        stringBuilder.append(object);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

