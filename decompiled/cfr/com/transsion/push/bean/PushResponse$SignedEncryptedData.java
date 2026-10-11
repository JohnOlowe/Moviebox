/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.bean;

public class PushResponse$SignedEncryptedData {
    public String data;
    public String sign;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DataContent{data='");
        String string2 = this.data;
        stringBuilder.append(string2);
        char c9 = '\'';
        stringBuilder.append(c9);
        stringBuilder.append(", sign='");
        String string3 = this.sign;
        stringBuilder.append(string3);
        stringBuilder.append(c9);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

