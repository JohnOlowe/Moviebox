/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.bean;

import com.transsion.push.bean.PushResponse$SignedEncryptedData;

public class PushResponse {
    public PushResponse$SignedEncryptedData data;
    public String message;
    public int status;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PushResponse{status=");
        int n8 = this.status;
        stringBuilder.append(n8);
        stringBuilder.append(", message='");
        Object object = this.message;
        stringBuilder.append((String)object);
        stringBuilder.append('\'');
        stringBuilder.append(", data=");
        object = this.data;
        stringBuilder.append(object);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

