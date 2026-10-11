/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.bean;

public class PushRequest {
    public String data;
    public String key;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PushRequest{key='");
        String string2 = this.key;
        stringBuilder.append(string2);
        char c9 = '\'';
        stringBuilder.append(c9);
        stringBuilder.append(", data='");
        String string3 = this.data;
        stringBuilder.append(string3);
        stringBuilder.append(c9);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

