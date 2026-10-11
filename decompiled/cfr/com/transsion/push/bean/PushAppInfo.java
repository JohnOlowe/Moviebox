/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.bean;

public class PushAppInfo {
    public String appId;
    public String appKey;
    public String appVersion;
    public long appVersionCode;
    public int noticeEnable;
    public String pkg;
    public String sdkVersion;
    public int sdkVersionCode;
    public String token;
    public long updateTime;
    public String vaid;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PushAppInfo{pkg='");
        String string2 = this.pkg;
        stringBuilder.append(string2);
        int n8 = 39;
        stringBuilder.append((char)n8);
        stringBuilder.append(", appId='");
        String string3 = this.appId;
        stringBuilder.append(string3);
        stringBuilder.append((char)n8);
        stringBuilder.append(", appKey='");
        string3 = this.appKey;
        stringBuilder.append(string3);
        stringBuilder.append((char)n8);
        stringBuilder.append(", vaid='");
        string3 = this.vaid;
        stringBuilder.append(string3);
        stringBuilder.append((char)n8);
        stringBuilder.append(", token='");
        string3 = this.token;
        stringBuilder.append(string3);
        stringBuilder.append((char)n8);
        stringBuilder.append(", sdkVersion='");
        string3 = this.sdkVersion;
        stringBuilder.append(string3);
        stringBuilder.append((char)n8);
        stringBuilder.append(", sdkVersionCode=");
        int n9 = this.sdkVersionCode;
        stringBuilder.append(n9);
        stringBuilder.append(", appVersion='");
        string3 = this.appVersion;
        stringBuilder.append(string3);
        stringBuilder.append((char)n8);
        stringBuilder.append(", appVersionCode=");
        long l8 = this.appVersionCode;
        stringBuilder.append(l8);
        stringBuilder.append(", updateTime=");
        l8 = this.updateTime;
        stringBuilder.append(l8);
        stringBuilder.append(", noticeEnable=");
        n8 = this.noticeEnable;
        stringBuilder.append(n8);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

