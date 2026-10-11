/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.bean;

import java.util.HashMap;

public class DatabaseBean {
    public HashMap maps;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DatabaseBean{maps=");
        HashMap hashMap = this.maps;
        stringBuilder.append(hashMap);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

