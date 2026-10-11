/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.bean;

public class PushPointInfo {
    public String evt;
    public int id;

    public PushPointInfo(int n8, String string2) {
        this.id = n8;
        this.evt = string2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PushPointInfo{id=");
        int n8 = this.id;
        stringBuilder.append(n8);
        stringBuilder.append(", evt='");
        String string2 = this.evt;
        stringBuilder.append(string2);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

