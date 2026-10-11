/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.bean;

public class PushRequest$SelfDestroyContentData {
    public String appId;
    public String appKey;
    public String appVersion;
    public int appVersionCode;
    public String clientId;
    public int confVersion;
    public String sdkVersion;
    public int sdkVersionCode;
    public int whitelistVersion;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SelfDestroyContentData{appId='");
        String string2 = this.appId;
        stringBuilder.append(string2);
        int n8 = 39;
        stringBuilder.append((char)n8);
        stringBuilder.append(", appKey='");
        String string3 = this.appKey;
        stringBuilder.append(string3);
        stringBuilder.append((char)n8);
        stringBuilder.append(", clientId='");
        string3 = this.clientId;
        stringBuilder.append(string3);
        stringBuilder.append((char)n8);
        stringBuilder.append(", sdkVersion='");
        string3 = this.sdkVersion;
        stringBuilder.append(string3);
        stringBuilder.append((char)n8);
        stringBuilder.append(", appVersion='");
        string3 = this.appVersion;
        stringBuilder.append(string3);
        stringBuilder.append((char)n8);
        stringBuilder.append(", confVersion=");
        n8 = this.confVersion;
        stringBuilder.append(n8);
        stringBuilder.append(", appVersionCode=");
        n8 = this.appVersionCode;
        stringBuilder.append(n8);
        stringBuilder.append(", sdkVersionCode=");
        n8 = this.sdkVersionCode;
        stringBuilder.append(n8);
        stringBuilder.append(", whitelistVersion=");
        n8 = this.whitelistVersion;
        stringBuilder.append(n8);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

