/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.bean;

import com.transsion.push.bean.ConfigInfo$Config;
import com.transsion.push.bean.ConfigInfo$Whitelist;
import java.util.Arrays;

public class ConfigInfo {
    public String clientId;
    public ConfigInfo$Config config;
    public boolean configRefresh;
    public String[] destroyAppIds;
    public boolean nextWithApp;
    public boolean nextWithDetail;
    public boolean startPointReport;
    public int syncInfoInterval;
    public ConfigInfo$Whitelist whitelist;
    public boolean whitelistRefresh;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ConfigInfo{clientId='");
        Object object = this.clientId;
        stringBuilder.append((String)object);
        stringBuilder.append('\'');
        stringBuilder.append(", nextWithApp=");
        int n8 = this.nextWithApp;
        stringBuilder.append(n8 != 0);
        stringBuilder.append(", nextWithDetail=");
        n8 = this.nextWithDetail;
        stringBuilder.append(n8 != 0);
        stringBuilder.append(", configRefresh=");
        n8 = this.configRefresh;
        stringBuilder.append(n8 != 0);
        stringBuilder.append(", whitelistRefresh=");
        n8 = this.whitelistRefresh;
        stringBuilder.append(n8 != 0);
        stringBuilder.append(", config=");
        object = this.config;
        stringBuilder.append(object);
        stringBuilder.append(", whitelist=");
        object = this.whitelist;
        stringBuilder.append(object);
        stringBuilder.append(", startPointReport=");
        n8 = this.startPointReport;
        stringBuilder.append(n8 != 0);
        stringBuilder.append(", destroyAppIds=");
        object = Arrays.toString(this.destroyAppIds);
        stringBuilder.append((String)object);
        stringBuilder.append(", syncInfoInterval=");
        n8 = this.syncInfoInterval;
        stringBuilder.append(n8);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

