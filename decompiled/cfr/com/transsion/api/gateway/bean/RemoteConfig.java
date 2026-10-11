/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.bean;

import java.util.List;

public class RemoteConfig {
    public boolean activateGatewayDns;
    public boolean activateTracking;
    public int configVersion;
    public String gatewayHost;
    public List gatewayIp;
    public List gatewayStrategy;
    public long metricsInterval;
    public long refreshInterval;
    public int requestTimeout;
    public boolean useGateway;
    public List useGatewayHostList;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RemoteConfig{useGateway=");
        int n8 = this.useGateway;
        stringBuilder.append(n8 != 0);
        stringBuilder.append(", activateGatewayDns=");
        n8 = this.activateGatewayDns;
        stringBuilder.append(n8 != 0);
        stringBuilder.append(", activateTracking=");
        n8 = this.activateTracking;
        stringBuilder.append(n8 != 0);
        stringBuilder.append(", requestTimeout=");
        n8 = this.requestTimeout;
        stringBuilder.append(n8);
        stringBuilder.append(", configVersion=");
        n8 = this.configVersion;
        stringBuilder.append(n8);
        stringBuilder.append(", gatewayHost='");
        Object object = this.gatewayHost;
        stringBuilder.append((String)object);
        stringBuilder.append('\'');
        stringBuilder.append(", gatewayIp=");
        object = this.gatewayIp;
        stringBuilder.append(object);
        stringBuilder.append(", useGatewayHostList=");
        object = this.useGatewayHostList;
        stringBuilder.append(object);
        stringBuilder.append(", gatewayStrategy=");
        object = this.gatewayStrategy;
        stringBuilder.append(object);
        stringBuilder.append(", refreshInterval=");
        long l8 = this.refreshInterval;
        stringBuilder.append(l8);
        stringBuilder.append(", metricsInterval=");
        l8 = this.metricsInterval;
        stringBuilder.append(l8);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

