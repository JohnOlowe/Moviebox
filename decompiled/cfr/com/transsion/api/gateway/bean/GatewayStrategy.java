/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.bean;

public class GatewayStrategy {
    public long connectTimeout;
    public boolean noDns;
    public long readTimeout;
    public boolean useOriginHost;

    public long getConnectTimeout() {
        return this.connectTimeout;
    }

    public long getReadTimeout() {
        return this.readTimeout;
    }

    public boolean isNoDns() {
        return this.noDns;
    }

    public boolean isUseOriginHost() {
        return this.useOriginHost;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("GatewayStrategy{useOriginHost=");
        boolean bl = this.useOriginHost;
        stringBuilder.append(bl);
        stringBuilder.append(", noDns=");
        bl = this.noDns;
        stringBuilder.append(bl);
        stringBuilder.append(", readTimeout=");
        long l8 = this.readTimeout;
        stringBuilder.append(l8);
        stringBuilder.append(", connectTimeout=");
        l8 = this.connectTimeout;
        stringBuilder.append(l8);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

