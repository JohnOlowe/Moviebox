/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.bean;

import java.util.ArrayList;

public class PushRequest$TopicContentData {
    public String action;
    public String appId;
    public String appKey;
    public String appVersion;
    public int appVersionCode;
    public String clientId;
    public String gaid;
    public String sdkVersion;
    public int sdkVersionCode;
    public ArrayList topics;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TopicContentData{clientId='");
        String string2 = this.clientId;
        stringBuilder.append(string2);
        char c9 = '\'';
        stringBuilder.append(c9);
        stringBuilder.append(", gaid='");
        Object object = this.gaid;
        stringBuilder.append((String)object);
        stringBuilder.append(c9);
        stringBuilder.append(", appId='");
        object = this.appId;
        stringBuilder.append((String)object);
        stringBuilder.append(c9);
        stringBuilder.append(", appKey='");
        object = this.appKey;
        stringBuilder.append((String)object);
        stringBuilder.append(c9);
        stringBuilder.append(", appVersion='");
        object = this.appVersion;
        stringBuilder.append((String)object);
        stringBuilder.append(c9);
        stringBuilder.append(", appVersionCode='");
        int n8 = this.appVersionCode;
        stringBuilder.append(n8);
        stringBuilder.append(c9);
        stringBuilder.append(", sdkVersion='");
        object = this.sdkVersion;
        stringBuilder.append((String)object);
        stringBuilder.append(c9);
        stringBuilder.append(", sdkVersionCode='");
        n8 = this.sdkVersionCode;
        stringBuilder.append(n8);
        stringBuilder.append(c9);
        stringBuilder.append(", topics=");
        object = this.topics;
        stringBuilder.append(object);
        stringBuilder.append(", action='");
        object = this.action;
        stringBuilder.append((String)object);
        stringBuilder.append(c9);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

