/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.bean;

public class ConfigInfo$Config {
    public int alarmCheckInterval;
    public int checkInterval;
    public int destroy;
    public int mobileUploadInterval;
    public int retryCount;
    public int retryInterval;
    public int uploadDelay;
    public int uploadInterval;
    public int version;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Config{version=");
        int n8 = this.version;
        stringBuilder.append(n8);
        stringBuilder.append(", checkInterval=");
        n8 = this.checkInterval;
        stringBuilder.append(n8);
        stringBuilder.append(", uploadInterval=");
        n8 = this.uploadInterval;
        stringBuilder.append(n8);
        stringBuilder.append(", uploadDelay=");
        n8 = this.uploadDelay;
        stringBuilder.append(n8);
        stringBuilder.append(", retryCount=");
        n8 = this.retryCount;
        stringBuilder.append(n8);
        stringBuilder.append(", retryInterval=");
        n8 = this.retryInterval;
        stringBuilder.append(n8);
        stringBuilder.append(", mobileUploadInterval=");
        n8 = this.mobileUploadInterval;
        stringBuilder.append(n8);
        stringBuilder.append(", alarmCheckInterval=");
        n8 = this.alarmCheckInterval;
        stringBuilder.append(n8);
        stringBuilder.append(", destroy=");
        n8 = this.destroy;
        stringBuilder.append(n8);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

