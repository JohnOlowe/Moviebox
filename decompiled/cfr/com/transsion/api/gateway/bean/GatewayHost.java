/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.bean;

import java.util.List;

public class GatewayHost {
    public List disablePath;
    public List enablePath;
    public String host;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("GatewayHost{host='");
        Object object = this.host;
        stringBuilder.append((String)object);
        stringBuilder.append('\'');
        stringBuilder.append(", enablePath=");
        object = this.enablePath;
        stringBuilder.append(object);
        stringBuilder.append(", disablePath=");
        object = this.disablePath;
        stringBuilder.append(object);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

