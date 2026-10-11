/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.bean;

import com.transsion.push.bean.TrackerConfig;

public class TrackerResponse {
    public TrackerConfig config;
    public String message;
    public int status;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TrackerResponse{status=");
        int n8 = this.status;
        stringBuilder.append(n8);
        stringBuilder.append(", message='");
        Object object = this.message;
        stringBuilder.append((String)object);
        stringBuilder.append('\'');
        stringBuilder.append(", config=");
        object = this.config;
        stringBuilder.append(object);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

