/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.bean;

public class TrackerConfig {
    public long reportTime;
    public int reportType;
    public int version;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TrackerConfig{reportType=");
        int n8 = this.reportType;
        stringBuilder.append(n8);
        stringBuilder.append(", reportTime=");
        long l8 = this.reportTime;
        stringBuilder.append(l8);
        stringBuilder.append(", version=");
        n8 = this.version;
        stringBuilder.append(n8);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

