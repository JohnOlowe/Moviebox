package com.transsion.api.gateway.config;

import com.transsion.api.gateway.bean.RemoteConfig;
import java.util.ArrayList;
import java.util.List;

/* compiled from: source */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f1554a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f1555b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f1556c;

    /* renamed from: d  reason: collision with root package name */
    public final int f1557d;

    /* renamed from: e  reason: collision with root package name */
    public final long f1558e;

    /* renamed from: f  reason: collision with root package name */
    public final int f1559f;

    /* renamed from: g  reason: collision with root package name */
    public final long f1560g;

    /* renamed from: h  reason: collision with root package name */
    public final String f1561h;

    /* renamed from: i  reason: collision with root package name */
    public final List f1562i;

    /* renamed from: j  reason: collision with root package name */
    public final List f1563j;

    /* renamed from: k  reason: collision with root package name */
    public final List f1564k;

    public a(C0004a aVar) {
        this.f1554a = aVar.f1565a;
        this.f1555b = aVar.f1566b;
        this.f1556c = aVar.f1567c;
        this.f1557d = aVar.f1568d;
        this.f1558e = aVar.f1569e;
        this.f1559f = aVar.f1573i;
        this.f1560g = aVar.f1570f;
        this.f1561h = aVar.f1571g;
        this.f1562i = aVar.f1572h;
        this.f1563j = aVar.f1574j;
        this.f1564k = aVar.f1575k;
    }

    public String toString() {
        return "GatewayConfig{activateGatewayDns=" + this.f1554a + ", useGateway=" + this.f1555b + ", activateTracking=" + this.f1556c + ", requestTimeout=" + this.f1557d + ", refreshInterval=" + this.f1558e + ", configVersion=" + this.f1559f + ", metricsInterval=" + this.f1560g + ", gatewayHost='" + this.f1561h + '\'' + ", gatewayIp=" + this.f1562i + ", useGatewayHostList=" + this.f1563j + ", gatewayStrategy=" + this.f1564k + '}';
    }

    /* renamed from: com.transsion.api.gateway.config.a$a  reason: collision with other inner class name */
    /* compiled from: source */
    public static final class C0004a {

        /* renamed from: a  reason: collision with root package name */
        public boolean f1565a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f1566b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f1567c;

        /* renamed from: d  reason: collision with root package name */
        public int f1568d;

        /* renamed from: e  reason: collision with root package name */
        public long f1569e;

        /* renamed from: f  reason: collision with root package name */
        public long f1570f;

        /* renamed from: g  reason: collision with root package name */
        public String f1571g;

        /* renamed from: h  reason: collision with root package name */
        public List f1572h;

        /* renamed from: i  reason: collision with root package name */
        public int f1573i;

        /* renamed from: j  reason: collision with root package name */
        public List f1574j;

        /* renamed from: k  reason: collision with root package name */
        public List f1575k;

        public C0004a() {
            this.f1565a = false;
            this.f1566b = false;
            this.f1567c = true;
            this.f1568d = 60000;
            this.f1569e = 3600000;
            this.f1570f = 3600000;
            this.f1573i = 0;
            this.f1574j = new ArrayList();
            this.f1575k = new ArrayList();
        }

        public C0004a a(RemoteConfig remoteConfig) {
            this.f1565a = remoteConfig.activateGatewayDns;
            this.f1566b = remoteConfig.useGateway;
            this.f1567c = remoteConfig.activateTracking;
            this.f1568d = remoteConfig.requestTimeout;
            this.f1569e = remoteConfig.refreshInterval;
            this.f1570f = remoteConfig.metricsInterval;
            this.f1574j = remoteConfig.useGatewayHostList;
            this.f1575k = remoteConfig.gatewayStrategy;
            this.f1573i = remoteConfig.configVersion;
            this.f1571g = remoteConfig.gatewayHost;
            this.f1572h = remoteConfig.gatewayIp;
            return this;
        }

        public C0004a(a aVar) {
            this.f1565a = aVar.f1554a;
            this.f1566b = aVar.f1555b;
            this.f1567c = aVar.f1556c;
            this.f1568d = aVar.f1557d;
            this.f1569e = aVar.f1558e;
            this.f1570f = aVar.f1560g;
            this.f1574j = aVar.f1563j;
            this.f1575k = aVar.f1564k;
            this.f1573i = aVar.f1559f;
            this.f1571g = aVar.f1561h;
            this.f1572h = aVar.f1562i;
        }
    }
}
