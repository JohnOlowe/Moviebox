/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.config;

import com.transsion.api.gateway.bean.RemoteConfig;
import com.transsion.api.gateway.config.a;
import java.util.ArrayList;
import java.util.List;

public final class a$a {
    public boolean a;
    public boolean b;
    public boolean c;
    public int d;
    public long e;
    public long f;
    public String g;
    public List h;
    public int i;
    public List j;
    public List k;

    public a$a() {
        ArrayList arrayList;
        long l8;
        this.a = false;
        this.b = false;
        this.c = true;
        this.d = 60000;
        this.e = l8 = 3600000L;
        this.f = l8;
        this.i = 0;
        this.j = arrayList = new ArrayList();
        this.k = arrayList = new ArrayList();
    }

    public a$a(a object) {
        long l8;
        int n8;
        this.a = n8 = ((a)object).a;
        this.b = n8 = ((a)object).b;
        this.c = n8 = ((a)object).c;
        this.d = n8 = ((a)object).d;
        this.e = l8 = ((a)object).e;
        this.f = l8 = ((a)object).g;
        Object object2 = ((a)object).j;
        this.j = object2;
        object2 = ((a)object).k;
        this.k = object2;
        this.i = n8 = ((a)object).f;
        this.g = object2 = ((a)object).h;
        this.h = object = ((a)object).i;
    }

    public a$a a(RemoteConfig object) {
        long l8;
        int n8;
        this.a = n8 = ((RemoteConfig)object).activateGatewayDns;
        this.b = n8 = ((RemoteConfig)object).useGateway;
        this.c = n8 = ((RemoteConfig)object).activateTracking;
        this.d = n8 = ((RemoteConfig)object).requestTimeout;
        this.e = l8 = ((RemoteConfig)object).refreshInterval;
        this.f = l8 = ((RemoteConfig)object).metricsInterval;
        Object object2 = ((RemoteConfig)object).useGatewayHostList;
        this.j = object2;
        object2 = ((RemoteConfig)object).gatewayStrategy;
        this.k = object2;
        this.i = n8 = ((RemoteConfig)object).configVersion;
        this.g = object2 = ((RemoteConfig)object).gatewayHost;
        this.h = object = ((RemoteConfig)object).gatewayIp;
        return this;
    }
}

