/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.bean;

import java.util.List;

public class ConfigInfo$Whitelist {
    public List apps;
    public int version;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Whitelist{version=");
        int n8 = this.version;
        stringBuilder.append(n8);
        stringBuilder.append(", apps=");
        List list2 = this.apps;
        stringBuilder.append(list2);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

